package com.fcbox.appmanager.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fcbox.appmanager.model.AppInfo
import com.fcbox.appmanager.model.DownloadStatus
import com.fcbox.appmanager.utils.ApkDownloader
import com.fcbox.appmanager.utils.ApkInstaller
import com.fcbox.appmanager.utils.DownloadProgress
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * 应用管家 ViewModel
 */
class AppManagerViewModel : ViewModel() {
    
    private val _appList = MutableStateFlow<List<AppInfo>>(emptyList())
    val appList: StateFlow<List<AppInfo>> = _appList.asStateFlow()
    
    // 下载进度映射 (appId -> progress)
    private val _downloadProgress = MutableStateFlow<Map<String, Int>>(emptyMap())
    val downloadProgress: StateFlow<Map<String, Int>> = _downloadProgress.asStateFlow()
    
    // 版本类型列表（不再使用全局列表，改用 getVersionTypesForApp 方法）
    
    /**
     * 获取应用的版本类型列表
     */
    fun getVersionTypesForApp(appId: String): List<String> {
        return when (appId) {
            "driver" -> listOf("大网通用", "E栈", "速递易", "售卖Saas")
            "app" -> listOf("大网通用", "售卖", "双面柜", "存包柜", "寄件盒")
            else -> emptyList()
        }
    }
    
    init {
        loadApps()
    }
    
    /**
     * 加载应用列表
     */
    private fun loadApps() {
        // 初始化应用列表
        _appList.value = listOf(
            // 丰巢驱动 - 下载安装后会在设备桌面出现独立APP
            AppInfo(
                id = "driver",
                name = "丰巢驱动",
                description = "快递柜驱动程序，用于配置柜机参数和硬件测试",
                version = "fcbox_driver_cabinet_v1.93.0",
                packageName = "com.fcbox.driver.cabinet",
                isInstalled = false,
                hasUpdate = false,
                downloadStatus = DownloadStatus.NOT_DOWNLOADED,
                downloadProgress = 0
            ),
            // 未下载的应用
            AppInfo(
                id = "app",
                name = "丰巢应用",
                description = "丰巢柜机业务APP",
                version = "1.0.0",
                packageName = "com.fcbox.core",
                isInstalled = false,
                hasUpdate = false,
                downloadStatus = DownloadStatus.NOT_DOWNLOADED,
                downloadProgress = 0
            ),
            AppInfo(
                id = "monitor",
                name = "丰巢监控",
                description = "VAS监控软件",
                version = "1.0.0",
                packageName = "com.fcbox.monitor",
                isInstalled = false,
                hasUpdate = false,
                downloadStatus = DownloadStatus.NOT_DOWNLOADED,
                downloadProgress = 0
            ),
            AppInfo(
                id = "panshi",
                name = "磐石",
                description = "系统安全与管理平台",
                version = "1.0.0",
                packageName = "com.fcbox.panshi",
                isInstalled = false,
                hasUpdate = false,
                downloadStatus = DownloadStatus.NOT_DOWNLOADED,
                downloadProgress = 0
            )
        )
    }
    
    /**
     * 检查应用更新
     */
    fun checkUpdates() {
        viewModelScope.launch {
            // 模拟检查更新耗时
            delay(500)
            
            // 模拟更新应用列表的 hasUpdate 状态
            // 这里简单地让所有已安装应用都显示有更新，或者根据ID特定设置
            _appList.value = _appList.value.map { app ->
                if (app.isInstalled) {
                    app.copy(hasUpdate = true)
                } else {
                    app
                }
            }
            
            withContext(Dispatchers.Main) {
                // 可以发送个Toast提示
            }
        }
    }
    
    /**
     * 下载应用APK并安装
     * @param context 上下文
     * @param appId 应用ID
     * @param versionType 选择的版本类型
     */
    fun downloadApp(context: Context, appId: String, versionType: String) {
        viewModelScope.launch {
            val app = getAppById(appId) ?: return@launch
            
            try {
                // 确定目标版本号
                val targetVersion = when (appId) {
                    "driver" -> {
                        when (versionType) {
                            "大网通用" -> "fcbox_driver_cabinet_v1.93.0"
                            "E栈" -> "ek_driver_cabinet_v1.5.0"
                            "速递易" -> "sdy_driver_cabinet_v1.16.0"
                            "售卖Saas" -> "saas_driver_cabinet_v1.0.0"
                            else -> app.version
                        }
                    }
                    "app" -> {
                        when (versionType) {
                            "大网通用" -> "fcbox_core_v1.298.4"
                            "售卖" -> "vending_cabinet_v1.0.0"
                            "双面柜" -> "double_sided_cabinet_v1.0.0"
                            "存包柜" -> "locker_cabinet_v1.0.0"
                            "寄件盒" -> "box_cabinet_v1.0.0"
                            else -> app.version
                        }
                    }
                    else -> app.version
                }

                // 立即更新状态为下载中
                updateAppStatus(appId, DownloadStatus.DOWNLOADING, 0, versionType)
                
                // 模拟下载进度（假进度）
                for (i in 0..100 step 5) {
                    delay(200) // 每200毫秒增加5%，总共4秒完成
                    updateAppStatus(appId, DownloadStatus.DOWNLOADING, i, versionType)
                }
                
                // 下载完成，更新为已下载状态（等待安装）
                updateAppStatus(appId, DownloadStatus.DOWNLOADED, 100, versionType)
                _appList.value = _appList.value.map { appItem ->
                    if (appItem.id == appId) {
                        appItem.copy(
                            downloadStatus = DownloadStatus.DOWNLOADED,
                            downloadProgress = 100,
                            isInstalled = false,
                            hasUpdate = false,
                            versionType = versionType,
                            version = targetVersion // 更新为对应类型的版本号
                        )
                    } else {
                        appItem
                    }
                }
                
                /* 原来的真实下载逻辑（已注释）
                // 获取APK下载URL（实际应该从服务器API获取）
                val apkUrl = ApkDownloader.getApkUrl(appId, versionType)
                val fileName = "${app.packageName}_${versionType}_${app.version}.apk"
                
                // 下载APK
                var downloadedFile: java.io.File? = null
                ApkDownloader.downloadApk(context, appId, versionType, apkUrl, fileName)
                    .catch { e ->
                        // 下载失败，重置状态
                        withContext(Dispatchers.Main) {
                            updateAppStatus(appId, DownloadStatus.NOT_DOWNLOADED, 0, null)
                        }
                        throw e
                    }
                    .collect { progress ->
                        // 在主线程更新下载进度，确保UI能及时刷新
                        withContext(Dispatchers.Main) {
                            updateAppStatus(appId, DownloadStatus.DOWNLOADING, progress.progress, versionType)
                        }
                        downloadedFile = progress.file
                    }
                */
            } catch (e: Exception) {
                // 下载失败，重置状态
                updateAppStatus(appId, DownloadStatus.NOT_DOWNLOADED, 0, null)
            }
        }
    }
    
    /**
     * 安装应用
     * @param context 上下文
     * @param appId 应用ID
     */
    fun installApp(context: Context, appId: String) {
        viewModelScope.launch {
            val app = getAppById(appId) ?: return@launch
            
            withContext(Dispatchers.Main) {
                android.widget.Toast.makeText(context, "正在安装 ${app.name}...", android.widget.Toast.LENGTH_SHORT).show()
            }
            
            // 模拟安装耗时
            delay(1500)
            
            // 安装完成
            updateAppStatus(appId, DownloadStatus.INSTALLED, 0)
            _appList.value = _appList.value.map { appItem ->
                if (appItem.id == appId) {
                    appItem.copy(
                        downloadStatus = DownloadStatus.INSTALLED,
                        isInstalled = true
                    )
                } else {
                    appItem
                }
            }
            
            withContext(Dispatchers.Main) {
                android.widget.Toast.makeText(context, "${app.name} 安装完成", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    /**
     * 更新应用
     * @param context 上下文
     * @param appId 应用ID
     * @param versionType 选择的版本类型（可选，如果为空则使用当前版本类型）
     */
    fun updateApp(context: Context, appId: String, versionType: String? = null) {
        viewModelScope.launch {
            val app = getAppById(appId)
            val selectedVersionType = versionType ?: app?.versionType ?: getVersionTypesForApp(appId).firstOrNull() ?: ""
            downloadApp(context, appId, selectedVersionType)
        }
    }
    
    /**
     * 更新应用状态
     */
    private fun updateAppStatus(appId: String, status: DownloadStatus, progress: Int, versionType: String? = null) {
        // 创建新的列表实例，确保StateFlow能检测到变化
        _appList.value = _appList.value.map { app ->
            if (app.id == appId) {
                app.copy(
                    downloadStatus = status,
                    downloadProgress = progress,
                    versionType = versionType ?: app.versionType
                )
            } else {
                app
            }
        }
    }
    
    /**
     * 根据ID获取应用信息
     */
    fun getAppById(id: String): AppInfo? {
        return _appList.value.find { it.id == id }
    }
    
    /**
     * 检查是否有正在下载的应用
     */
    fun hasDownloadingApp(): Boolean {
        return _appList.value.any { it.downloadStatus == DownloadStatus.DOWNLOADING }
    }
    
    /**
     * 获取下载中的应用列表
     */
    fun getDownloadingApps(): List<AppInfo> {
        return _appList.value.filter { it.downloadStatus == DownloadStatus.DOWNLOADING }
    }
    
    /**
     * 卸载应用
     */
    fun uninstallApp(appId: String) {
        viewModelScope.launch {
            // 模拟卸载延迟
            delay(500)
            
            // 更新应用状态为未下载，清除版本类型
            _appList.value = _appList.value.map { app ->
                if (app.id == appId) {
                    app.copy(
                        downloadStatus = DownloadStatus.NOT_DOWNLOADED,
                        downloadProgress = 0,
                        isInstalled = false,
                        hasUpdate = false,
                        versionType = null
                    )
                } else {
                    app
                }
            }
        }
    }

    /**
     * 刷新应用安装状态
     */
    fun refreshAppStatus(context: Context) {
        viewModelScope.launch {
            _appList.value = _appList.value.map { app ->
                // 如果正在下载，不更新状态
                if (app.downloadStatus == DownloadStatus.DOWNLOADING) {
                    app
                } else {
                    val isInstalled = ApkInstaller.isAppInstalled(context, app.packageName)
                    
                    if (isInstalled) {
                        // 读取版本变体标识
                        val variant = ApkInstaller.getAppMetaData(context, app.packageName, "fcbox.app.variant")
                        val detectedVersionType = when (variant) {
                            "general" -> "大网通用"
                            "saas" -> "售卖Saas"
                            else -> app.versionType
                        }
                        
                        // 读取真实版本号
                        val realVersion = ApkInstaller.getAppVersionName(context, app.packageName)

                        app.copy(
                            isInstalled = true,
                            downloadStatus = DownloadStatus.INSTALLED,
                            downloadProgress = 0,
                            versionType = detectedVersionType,
                            version = realVersion ?: app.version
                        )
                    } else {
                        app.copy(
                            isInstalled = false,
                            downloadStatus = DownloadStatus.NOT_DOWNLOADED,
                            downloadProgress = 0
                        )
                    }
                }
            }
            
            withContext(Dispatchers.Main) {
                android.widget.Toast.makeText(context, "已刷新应用状态", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * 启动应用
     */
    fun launchApp(context: Context, app: AppInfo) {
        // 读取真实版本变体
        val variant = ApkInstaller.getAppMetaData(context, app.packageName, "fcbox.app.variant")
        val realType = when (variant) {
            "general" -> "大网通用"
            "saas" -> "售卖Saas"
            else -> null
        }
        
        // 如果版本不匹配，仅提示但不阻止启动
        if (realType != null && app.versionType != null && realType != app.versionType) {
            android.widget.Toast.makeText(
                context, 
                "注意：版本不匹配\n实际安装: $realType\n预期: ${app.versionType}", 
                android.widget.Toast.LENGTH_SHORT
            ).show()
        } else if (realType != null) {
            android.widget.Toast.makeText(context, "正在启动 $realType 版本", android.widget.Toast.LENGTH_SHORT).show()
        } else {
            android.widget.Toast.makeText(context, "正在启动: ${app.packageName}", android.widget.Toast.LENGTH_SHORT).show()
        }

        try {
            val intent = context.packageManager.getLaunchIntentForPackage(app.packageName)
            if (intent != null) {
                intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            } else {
                android.widget.Toast.makeText(context, "未找到应用: ${app.packageName}，请确认是否已真实安装", android.widget.Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            android.widget.Toast.makeText(context, "启动失败: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}

