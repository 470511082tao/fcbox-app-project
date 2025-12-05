package com.fcbox.appmanager.utils

import android.content.Context
import android.os.Environment
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

/**
 * APK下载工具类
 */
object ApkDownloader {
    
    private val client = OkHttpClient()
    
    /**
     * 获取APK下载目录
     */
    fun getDownloadDirectory(context: Context): File {
        val directory = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            // Android 10及以上使用应用私有目录
            File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "apks")
        } else {
            // Android 10以下使用公共下载目录
            File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "fcbox_apks")
        }
        
        if (!directory.exists()) {
            directory.mkdirs()
        }
        
        return directory
    }
    
    /**
     * 下载/拷贝APK文件
     * @param context 上下文
     * @param appId 应用ID
     * @param versionType 版本类型
     * @param url APK下载地址（当没有本地APK时使用）
     * @param fileName 保存的文件名
     */
    fun downloadApk(
        context: Context,
        appId: String,
        versionType: String,
        url: String,
        fileName: String
    ): Flow<DownloadProgress> = flow {
        val downloadDir = getDownloadDirectory(context)
        val file = File(downloadDir, fileName)
        
        val localAssetName = getLocalApkAssetName(appId, versionType)
        if (localAssetName != null && assetExists(context, localAssetName)) {
            copyFromAssets(context, localAssetName, file).collect { emit(it) }
            return@flow
        }
        
        var outputFile: FileOutputStream? = null
        var inputStream: java.io.InputStream? = null
        
        try {
            val request = Request.Builder().url(url).build()
            val response = client.newCall(request).execute()
            
            if (!response.isSuccessful) {
                throw IOException("下载失败: ${response.code}")
            }
            
            val body = response.body ?: throw IOException("响应体为空")
            val contentLength = body.contentLength()
            
            outputFile = FileOutputStream(file)
            inputStream = body.byteStream()
            
            val buffer = ByteArray(8192)
            var totalBytesRead = 0L
            var bytesRead: Int
            
            while (inputStream.read(buffer).also { bytesRead = it } != -1) {
                outputFile.write(buffer, 0, bytesRead)
                totalBytesRead += bytesRead
                
                val progress = if (contentLength > 0) {
                    ((totalBytesRead * 100) / contentLength).toInt()
                } else {
                    0
                }
                
                emit(DownloadProgress(progress, totalBytesRead, contentLength, file))
            }
            
            outputFile.flush()
            emit(DownloadProgress(100, contentLength, contentLength, file))
            
        } catch (e: Exception) {
            throw IOException("下载失败: ${e.message}", e)
        } finally {
            inputStream?.close()
            outputFile?.close()
        }
    }
    
    /**
     * 从assets拷贝本地APK（用于离线演示）
     */
    private fun copyFromAssets(
        context: Context,
        assetName: String,
        destination: File
    ): Flow<DownloadProgress> = flow {
        context.assets.open(assetName).use { input ->
            FileOutputStream(destination).use { output ->
                val total = input.available().toLong()
                val buffer = ByteArray(8192)
                var totalBytesRead = 0L
                var bytesRead: Int
                
                // 先emit 0%进度，确保UI能看到下载开始
                emit(DownloadProgress(0, 0, total, destination))
                
                while (input.read(buffer).also { bytesRead = it } != -1) {
                    output.write(buffer, 0, bytesRead)
                    totalBytesRead += bytesRead
                    
                    val progress = if (total > 0) {
                        ((totalBytesRead * 100) / total).toInt()
                    } else {
                        0
                    }
                    
                    // 确保进度至少有1%，避免太快看不到
                    val displayProgress = maxOf(progress, 1)
                    emit(DownloadProgress(displayProgress, totalBytesRead, total, destination))
                    
                    // 添加小延迟，让进度条可见
                    kotlinx.coroutines.delay(10)
                }
                output.flush()
                emit(DownloadProgress(100, total, total, destination))
            }
        }
    }
    
    /**
     * 判断assets内是否存在APK
     */
    private fun assetExists(context: Context, assetName: String): Boolean {
        return try {
            context.assets.open(assetName).close()
            true
        } catch (e: IOException) {
            false
        }
    }
    
    /**
     * 获取本地APK资源名
     */
    private fun getLocalApkAssetName(appId: String, versionType: String): String? {
        return when (appId) {
            "driver" -> "apks/driver_demo.apk"
            else -> null
        }
    }
    
    /**
     * 获取模拟APK下载URL（用于演示，实际应该从服务器获取）
     */
    fun getApkUrl(appId: String, versionType: String): String {
        // TODO: 替换为实际的APK下载地址
        return "https://example.com/apks/$appId/${versionType}_v1.0.0.apk"
    }
}

/**
 * 下载进度数据类
 */
data class DownloadProgress(
    val progress: Int,        // 进度 0-100
    val downloaded: Long,     // 已下载字节数
    val total: Long,          // 总字节数
    val file: File            // 下载的文件
)

