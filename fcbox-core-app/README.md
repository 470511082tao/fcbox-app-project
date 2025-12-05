# 丰巢核心应用 (Fcbox Core App)

这是一个基于参考图片开发的丰巢应用（简易版）。

## 功能模块

项目结构参考了 `downloader-android-app` 和 `driver-test-app`，使用 Kotlin 和 Jetpack Compose 开发。

### 首页 (Home Screen)

包含以下部分：
1.  **顶部栏 (Top Bar)**: 显示当前位置 ("永新汇二号楼...") 和语言切换按钮。
2.  **活动 Banner (Promo Banner)**: 展示 "89元起 三件任意洗" 促销信息。
3.  **储物服务 & 生活服务**:
    *   储物下单、存放开门
    *   洗衣洗鞋 (顺丰免费取送)
4.  **快递服务**:
    *   取快递 (24小时服务)
    *   寄快递
5.  **底部功能区**: 鲜果上新、赚现金、下载APP。
6.  **底部栏**: 快递员/配送员登录入口。

## 技术栈

*   **语言**: Kotlin
*   **UI 框架**: Jetpack Compose (Material3)
*   **构建工具**: Gradle (Kotlin DSL)
*   **依赖**: AndroidX, Lifecycle, Navigation Compose

## 开发环境

*   Compile SDK: 34
*   Min SDK: 24
*   Java Version: 17

