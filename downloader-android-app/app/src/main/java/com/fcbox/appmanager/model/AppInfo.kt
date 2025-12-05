package com.fcbox.appmanager.model

/**
 * 应用下载状态
 */
enum class DownloadStatus {
    NOT_DOWNLOADED,    // 未下载
    DOWNLOADING,       // 下载中
    DOWNLOADED,        // 已下载
    INSTALLED          // 已安装
}

/**
 * 应用版本类型
 */
data class VersionType(
    val id: String,
    val name: String
)

/**
 * 应用信息数据模型
 */
data class AppInfo(
    val id: String,
    val name: String,
    val description: String,
    val version: String,
    val packageName: String,
    val icon: Int = 0,
    val isInstalled: Boolean = true,
    val hasUpdate: Boolean = false,
    val downloadStatus: DownloadStatus = DownloadStatus.INSTALLED,
    val downloadProgress: Int = 0, // 下载进度 0-100
    val versionType: String? = null // 版本类型，例如："大网通用"、"E栈"等
)

