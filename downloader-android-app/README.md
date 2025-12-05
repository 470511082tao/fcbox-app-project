# 丰巢应用管家

一款快递柜柜机机载安卓软件平台，内置多种软件应用，支持OTA下载和升级。

## 项目概述

**丰巢应用管家**是一个专为快递柜设计的应用管理平台，可以：
- 管理和启动多个内置应用
- 支持OTA远程更新
- 提供统一的应用管理界面

## 技术栈

- **语言**: Kotlin
- **UI框架**: Jetpack Compose
- **架构**: MVVM
- **最低API版本**: 24 (Android 7.0)
- **目标API版本**: 34 (Android 14)

## 项目结构

```
driver-android-app/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/fcbox/appmanager/
│   │       │   ├── model/              # 数据模型
│   │       │   │   └── AppInfo.kt      # 应用信息模型
│   │       │   ├── viewmodel/          # ViewModel层
│   │       │   │   └── AppManagerViewModel.kt
│   │       │   ├── ui/
│   │       │   │   ├── screens/        # UI界面
│   │       │   │   │   └── AppListScreen.kt      # 应用列表
│   │       │   │   └── theme/          # 主题配置
│   │       │   │       ├── Theme.kt
│   │       │   │       └── Type.kt
│   │       │   ├── navigation/         # 导航配置
│   │       │   │   └── NavGraph.kt
│   │       │   └── MainActivity.kt     # 主Activity
│   │       ├── res/                    # 资源文件
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## 内置应用

本项目作为应用管家下载器，支持下载和管理以下应用：
- 丰巢应用
- 丰巢监控
- 磐石

注：丰巢驱动作为独立APP，将在下载后出现在设备桌面。

## 构建和运行

### 前置要求

- Android Studio Hedgehog (2023.1.1) 或更高版本
- JDK 17
- Android SDK (API 34)

### 构建步骤

1. **克隆项目**
```bash
git clone <repository-url>
cd driver-android-app
```

2. **使用Android Studio打开项目**
   - 打开Android Studio
   - 选择 "Open an Existing Project"
   - 选择项目目录

3. **同步Gradle**
   - Android Studio会自动提示同步
   - 或手动点击 "File" > "Sync Project with Gradle Files"

4. **运行应用**
   - 连接Android设备或启动模拟器
   - 点击 "Run" 按钮或按 Shift+F10

### 命令行构建

```bash
# 调试版本
./gradlew assembleDebug

# 发布版本
./gradlew assembleRelease

# 安装到设备
./gradlew installDebug
```

## 功能说明

### 应用管家主界面
- 显示所有已安装的应用列表
- 支持点击进入对应应用
- 显示应用版本信息
- 支持检查更新功能

## 后续开发计划

- [ ] 实现OTA更新功能
- [ ] 添加更多内置应用
- [ ] 增加应用权限管理
- [ ] 添加日志系统
- [ ] 实现应用自动更新检查

## 开发规范

### 代码风格
- 遵循Kotlin官方编码规范
- 使用Jetpack Compose进行UI开发
- MVVM架构模式

### 命名规范
- 包名: `com.fcbox.appmanager`
- 类名: 大驼峰命名法 (PascalCase)
- 函数/变量: 小驼峰命名法 (camelCase)

## 许可证

版权所有 © 2025 丰巢科技

## 联系方式

如有问题或建议，请联系开发团队。

