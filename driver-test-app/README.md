# 丰巢驱动

一款独立的快递柜驱动程序应用，从丰巢应用管家中移植而来。

## 项目概述

**丰巢驱动**是一个专为快递柜设计的驱动程序应用，提供以下功能：
- 驱动配置：配置锁板及其他设备参数
- 资产烧录：生成资产编码并烧录
- 测试工具：整机硬件出厂测试或日常检查
- 固件管理：固件版本查看与升级
- 资产查阅：查看已烧录的资产信息

## 技术栈

- **语言**: Kotlin
- **UI框架**: Jetpack Compose
- **架构**: MVVM
- **最低API版本**: 24 (Android 7.0)
- **目标API版本**: 34 (Android 14)

## 项目结构

```
driver-test-app/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/fcbox/driver/
│   │       │   ├── MainActivity.kt              # 应用入口
│   │       │   ├── model/                       # 数据模型
│   │       │   ├── viewmodel/                   # ViewModel层
│   │       │   │   └── FlashViewModel.kt        # 烧录数据管理
│   │       │   ├── ui/
│   │       │   │   ├── screens/                 # UI界面
│   │       │   │   │   ├── DriverAppScreen.kt   # 驱动主界面
│   │       │   │   │   ├── FlashScreen.kt       # 烧录界面
│   │       │   │   │   ├── AssetQueryScreen.kt  # 资产查阅界面
│   │       │   │   │   ├── DriverConfigScreen.kt# 驱动配置界面
│   │       │   │   │   ├── TestToolScreen.kt    # 测试工具界面
│   │       │   │   │   └── FirmwareScreen.kt    # 固件管理界面
│   │       │   │   └── theme/                   # 主题配置
│   │       │   │       ├── Theme.kt
│   │       │   │       └── Type.kt
│   │       │   └── navigation/                  # 导航配置
│   │       │       └── NavRoutes.kt
│   │       ├── res/                             # 资源文件
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## 主要功能

### 1. 驱动配置
配置锁板、加热器、分接板、打印机等设备的参数。

### 2. 资产烧录
- 规格设置：设置柜机规格和拨码
- 参数设置：配置主柜和副柜的各种参数
- 完成烧录：生成并保存资产编码

### 3. 资产查阅
查看已烧录的资产信息，包括：
- 柜机规格
- Z00主柜信息
- L12副柜信息
- R12副柜信息
- 支持修改功能

### 4. 测试工具
硬件设备测试和诊断功能（功能开发中）

### 5. 固件管理
固件版本查看与升级功能（功能开发中）

## 构建和运行

### 前置要求

- Android Studio Hedgehog (2023.1.1) 或更高版本
- JDK 17
- Android SDK (API 34)

### 构建步骤

1. **打开项目**
   ```bash
   cd driver-test-app
   # 使用Android Studio打开项目
   ```

2. **同步Gradle**
   - Android Studio会自动提示同步
   - 或手动点击 "File" > "Sync Project with Gradle Files"

3. **运行应用**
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

## 开发规范

### 代码风格
- 遵循Kotlin官方编码规范
- 使用Jetpack Compose进行UI开发
- MVVM架构模式

### 命名规范
- 包名: `com.fcbox.driver`
- 类名: 大驼峰命名法 (PascalCase)
- 函数/变量: 小驼峰命名法 (camelCase)

## 许可证

版权所有 © 2025 丰巢科技

