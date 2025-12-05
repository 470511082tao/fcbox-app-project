package com.fcbox.appmanager.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fcbox.appmanager.model.AppInfo
import com.fcbox.appmanager.model.DownloadStatus
import com.fcbox.appmanager.viewmodel.AppManagerViewModel

/**
 * 应用列表主界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppListScreen(
    onAppClick: (String) -> Unit,
    onDownloadWithVersion: (String, String) -> Unit,
    onUpdateWithContext: (String) -> Unit,
    viewModel: AppManagerViewModel = viewModel()
) {
    val appList by viewModel.appList.collectAsState()
    val context = LocalContext.current
    
    // 设置菜单状态
    var showMenu by remember { mutableStateOf(false) }
    
    // 关于对话框状态
    var showAboutDialog by remember { mutableStateOf(false) }
    
    // 检查更新提示（模拟）
    var showUpdateToast by remember { mutableStateOf(false) }

    // 关于对话框
    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text("关于") },
            text = { 
                Column {
                    Text("丰巢应用管家")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("版本: downloader-flavors1_v1.5.0")
                }
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text("确定")
                }
            }
        )
    }

    // 检查更新提示框
    if (showUpdateToast) {
        AlertDialog(
            onDismissRequest = { showUpdateToast = false },
            title = { Text("检查更新") },
            text = { Text("当前已是最新版本") },
            confirmButton = {
                TextButton(onClick = { showUpdateToast = false }) {
                    Text("确定")
                }
            }
        )
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "丰巢应用管家",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                actions = {
                    IconButton(onClick = { 
                        viewModel.refreshAppStatus(context)
                        viewModel.checkUpdates() // 点击刷新时同时检查更新
                    }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "刷新",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    IconButton(onClick = { showMenu = true }) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "设置",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("检查更新") },
                            onClick = {
                                showMenu = false
                                showUpdateToast = true
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("关于") },
                            onClick = {
                                showMenu = false
                                showAboutDialog = true
                            }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "downloader-flavors1_v1.5.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(appList) { app ->
                AppCard(
                    app = app,
                    onDownloadClick = { selectedApp, versionType ->
                        // 使用用户选择的版本类型进行下载
                        onDownloadWithVersion(selectedApp.id, versionType)
                    },
                    onInstallClick = { selectedApp ->
                        viewModel.installApp(context, selectedApp.id)
                    },
                    onUninstallClick = { selectedApp ->
                        viewModel.uninstallApp(selectedApp.id)
                    },
                    onOpenClick = { selectedApp ->
                        viewModel.launchApp(context, selectedApp)
                    },
                    versionTypes = viewModel.getVersionTypesForApp(app.id)
                )
            }
        }
    }
}

/**
 * 应用卡片（参考Google Play商店样式）
 */
@Composable
fun AppCard(
    app: AppInfo,
    onDownloadClick: (AppInfo, String) -> Unit = { _, _ -> },
    onInstallClick: (AppInfo) -> Unit = {},
    onUninstallClick: (AppInfo) -> Unit = {},
    onOpenClick: (AppInfo) -> Unit = {},
    versionTypes: List<String> = emptyList()
) {
    val isDownloading = app.downloadStatus == DownloadStatus.DOWNLOADING
    val isDownloaded = app.downloadStatus == DownloadStatus.DOWNLOADED
    val isInstalled = app.downloadStatus == DownloadStatus.INSTALLED
    val isNotDownloaded = app.downloadStatus == DownloadStatus.NOT_DOWNLOADED
    
    // 版本选择对话框状态
    var showVersionDialog by remember { mutableStateOf(false) }
    var selectedVersionType by remember { mutableStateOf<String?>(null) }
    
    // 卸载确认对话框状态
    var showUninstallDialog by remember { mutableStateOf(false) }
    
    // 版本选择对话框
    if (showVersionDialog) {
        AlertDialog(
            onDismissRequest = { 
                showVersionDialog = false
                selectedVersionType = null
            },
            title = {
                Text(
                    text = "选择版本类型",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "请选择「${app.name}」要下载的版本：",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    
                    versionTypes.forEach { versionType ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedVersionType = versionType
                                }
                                .padding(vertical = 8.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedVersionType == versionType,
                                onClick = { selectedVersionType = versionType }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = versionType,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedVersionType?.let { versionType ->
                            showVersionDialog = false
                            onDownloadClick(app, versionType)
                            selectedVersionType = null
                        }
                    },
                    enabled = selectedVersionType != null
                ) {
                    Text("确认下载")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { 
                        showVersionDialog = false
                        selectedVersionType = null
                    }
                ) {
                    Text("取消")
                }
            }
        )
    }
    
    // 卸载确认对话框
    if (showUninstallDialog) {
        AlertDialog(
            onDismissRequest = { showUninstallDialog = false },
            title = {
                Text(
                    text = "确认卸载",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "确定要卸载「${app.name}」吗？卸载后需要重新下载才能使用。",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showUninstallDialog = false
                        onUninstallClick(app)
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("卸载")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showUninstallDialog = false }
                ) {
                    Text("取消")
                }
            }
        )
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 应用图标
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Android,
                        contentDescription = app.name,
                        modifier = Modifier.size(36.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // 应用信息
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = app.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        // 显示版本类型标签
                        if (!app.versionType.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = app.versionType,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = app.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2
                    )
                    // 下载安装后显示版本号
                    if (isInstalled) {
                        Spacer(modifier = Modifier.height(4.dp))
                        // 格式化版本号显示（仅保留vX.X.X部分，并统一添加v前缀）
                        val rawVersion = if (app.version.contains("_")) {
                            app.version.substringAfterLast("_")
                        } else {
                            app.version
                        }
                        
                        val displayVersion = if (rawVersion.startsWith("v", ignoreCase = true)) {
                            rawVersion
                        } else {
                            "v$rawVersion"
                        }
                        Text(
                            text = "版本: $displayVersion",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1
                        )

                        // 显示更新提示（模拟检测到云端更新）
                        if (app.hasUpdate) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = MaterialTheme.colorScheme.errorContainer
                            ) {
                                Text(
                                    text = "发现新版本",
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                // 操作按钮
                when {
                    isDownloading -> {
                        // 下载中：显示进度指示器
                        Box(
                            modifier = Modifier
                                .width(90.dp)
                                .height(40.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(28.dp),
                                strokeWidth = 3.dp
                            )
                        }
                    }
                    isDownloaded -> {
                        // 已下载未安装：显示安装按钮
                        Button(
                            onClick = { onInstallClick(app) },
                            modifier = Modifier
                                .width(90.dp)
                                .height(40.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text(
                                text = "安装",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    isInstalled -> {
                        // 已安装：显示更新按钮（如果有更新）、卸载和打开按钮
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // 模拟更新按钮
                            if (app.hasUpdate) {
                                Button(
                                    onClick = { /* 仅展示，不做操作 */ },
                                    modifier = Modifier
                                        .width(72.dp)
                                        .height(36.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.tertiary
                                    ),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text(
                                        text = "更新",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            OutlinedButton(
                                onClick = { showUninstallDialog = true },
                                modifier = Modifier
                                    .width(72.dp)
                                    .height(36.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MaterialTheme.colorScheme.error
                                ),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text(
                                    text = "卸载",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            Button(
                                onClick = { onOpenClick(app) },
                                modifier = Modifier
                                    .width(72.dp)
                                    .height(36.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text(
                                    text = "打开",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                    else -> {
                        // 未下载：显示下载按钮（点击弹出版本选择对话框）
                        Button(
                            onClick = { showVersionDialog = true },
                            modifier = Modifier
                                .width(90.dp)
                                .height(40.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text(
                                text = "下载",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
            
            // 下载进度条（仅在下载时显示）
            if (isDownloading) {
                Spacer(modifier = Modifier.height(12.dp))
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    LinearProgressIndicator(
                        progress = app.downloadProgress / 100f,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "下载中 ${app.downloadProgress}%",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
