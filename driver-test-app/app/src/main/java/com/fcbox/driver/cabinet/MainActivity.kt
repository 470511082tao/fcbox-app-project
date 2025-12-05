package com.fcbox.driver.cabinet

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fcbox.driver.cabinet.navigation.NavRoutes
import com.fcbox.driver.cabinet.ui.screens.CabinetTypeSelectionScreen
import com.fcbox.driver.cabinet.ui.screens.DriverAppScreen
import com.fcbox.driver.cabinet.ui.screens.FlashScreen
import com.fcbox.driver.cabinet.ui.screens.DriverConfigScreen
import com.fcbox.driver.cabinet.ui.screens.AssetQueryScreen
import com.fcbox.driver.cabinet.ui.screens.TestToolScreen
import com.fcbox.driver.cabinet.ui.screens.FirmwareScreen
import com.fcbox.driver.cabinet.ui.screens.FunctionTestScreen
import com.fcbox.driver.cabinet.ui.theme.FCBoxDriverTheme
import com.fcbox.driver.cabinet.utils.PreferenceUtils
import com.fcbox.driver.cabinet.viewmodel.FlashViewModel
import com.fcbox.driver.cabinet.viewmodel.FlashData

/**
 * 主Activity
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FCBoxDriverTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FCBoxDriverApp()
                }
            }
        }
    }
}

/**
 * 主应用组件
 */
@Composable
fun FCBoxDriverApp() {
    val navController = rememberNavController()
    val flashViewModel: FlashViewModel = viewModel()
    val context = LocalContext.current
    val activity = (context as? Activity)

    // 获取已保存的柜机类型
    var savedType by remember { mutableStateOf(PreferenceUtils.getCabinetType(context)) }
    
    // 强制每次启动都进入选择页
    val startDestination = NavRoutes.CABINET_SELECTION

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // 柜机类型选择界面
        composable(NavRoutes.CABINET_SELECTION) {
            CabinetTypeSelectionScreen(
                onTypeSelected = { type ->
                    // 保存选择并跳转
                    PreferenceUtils.saveCabinetType(context, type)
                    savedType = type
                    navController.navigate(NavRoutes.DRIVER_APP) {
                        // 移除 CABNET_SELECTION，防止回退
                        popUpTo(NavRoutes.CABINET_SELECTION) { inclusive = true }
                    }
                }
            )
        }

        // 丰巢驱动应用界面
        composable(NavRoutes.DRIVER_APP) {
            // 重新获取最新的类型（针对从设置返回的情况）
            val currentType = savedType ?: com.fcbox.driver.cabinet.model.CabinetType.GENERAL

            DriverAppScreen(
                cabinetType = currentType.displayName,
                onBackClick = {
                    activity?.finish()
                },
                onFlashClick = {
                    navController.navigate(NavRoutes.FLASH)
                },
                onConfigClick = {
                    navController.navigate(NavRoutes.DRIVER_CONFIG)
                },
                onTestToolClick = {
                    navController.navigate(NavRoutes.TEST_TOOL)
                },
                onFirmwareClick = {
                    navController.navigate(NavRoutes.FIRMWARE)
                },
                onChangeTypeClick = {
                    // 跳转回选择界面
                    navController.navigate(NavRoutes.CABINET_SELECTION) {
                        // 清除栈，确保返回键逻辑正确（或者不清除，看需求。这里清除了DRIVER_APP，让用户重新选择后重新进入）
                        // 如果不清除，用户按返回键会回到主页，但类型没变？
                        // 最好是清除当前栈，把Selection作为新栈顶
                         popUpTo(NavRoutes.DRIVER_APP) { inclusive = true }
                    }
                }
            )
        }

        // 烧录界面
        composable(NavRoutes.FLASH) {
            val flashData by flashViewModel.flashData.collectAsState()
            val currentType = savedType ?: com.fcbox.driver.cabinet.model.CabinetType.GENERAL
            
            // 如果已经有烧录数据，直接跳转到资产查阅界面
            LaunchedEffect(flashData) {
                if (flashData != null) {
                    navController.navigate(NavRoutes.ASSET_QUERY) {
                        // 清除烧录界面，避免返回时回到烧录界面
                        popUpTo(NavRoutes.FLASH) { inclusive = true }
                    }
                }
            }
            
            // 只有在没有烧录数据时才显示烧录界面
            if (flashData == null) {
                FlashScreen(
                    cabinetType = currentType.displayName,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onExitClick = {
                        // 退出到驱动应用主界面
                        navController.navigate(NavRoutes.DRIVER_APP) {
                            popUpTo(NavRoutes.FLASH) { inclusive = true }
                        }
                    },
                    onComplete = { cabinetSpec,
                        z00CabinetType, z00Supplier, z00Location, z00Function, z00Business, z00Serial, z00AssetCode,
                        l12CabinetType, l12Supplier, l12Location, l12Function, l12Business, l12Serial, l12AssetCode,
                        r12CabinetType, r12Supplier, r12Location, r12Function, r12Business, r12Serial, r12AssetCode ->
                        // 保存烧录数据到ViewModel
                        flashViewModel.saveFlashData(
                            FlashData(
                                cabinetSpec = cabinetSpec,
                                z00CabinetType = z00CabinetType,
                                z00Supplier = z00Supplier,
                                z00Location = z00Location,
                                z00Function = z00Function,
                                z00Business = z00Business,
                                z00Serial = z00Serial,
                                z00AssetCode = z00AssetCode,
                                l12CabinetType = l12CabinetType,
                                l12Supplier = l12Supplier,
                                l12Location = l12Location,
                                l12Function = l12Function,
                                l12Business = l12Business,
                                l12Serial = l12Serial,
                                l12AssetCode = l12AssetCode,
                                r12CabinetType = r12CabinetType,
                                r12Supplier = r12Supplier,
                                r12Location = r12Location,
                                r12Function = r12Function,
                                r12Business = r12Business,
                                r12Serial = r12Serial,
                                r12AssetCode = r12AssetCode
                            )
                        )
                        // 跳转到资产查阅界面
                        navController.navigate(NavRoutes.ASSET_QUERY)
                    }
                )
            }
        }

        // 资产查阅界面
        composable(NavRoutes.ASSET_QUERY) {
            val flashData by flashViewModel.flashData.collectAsState()
            val data = flashData ?: FlashData()
            val currentType = savedType ?: com.fcbox.driver.cabinet.model.CabinetType.GENERAL

            AssetQueryScreen(
                cabinetType = currentType.displayName,
                onBackClick = {
                    navController.popBackStack()
                },
                onExitClick = {
                    // 退出到驱动应用主界面
                    navController.navigate(NavRoutes.DRIVER_APP) {
                        popUpTo(NavRoutes.ASSET_QUERY) { inclusive = true }
                    }
                },
                onModifyClick = {
                    // 点击修改后，清除烧录数据，重新进入烧录流程
                    flashViewModel.clearFlashData()
                    navController.navigate(NavRoutes.FLASH) {
                        // 清除资产查阅界面，回到烧录界面
                        popUpTo(NavRoutes.ASSET_QUERY) { inclusive = true }
                    }
                },
                cabinetSpec = data.cabinetSpec,
                z00CabinetType = data.z00CabinetType,
                z00Supplier = data.z00Supplier,
                z00Location = data.z00Location,
                z00Function = data.z00Function,
                z00Business = data.z00Business,
                z00Serial = data.z00Serial,
                z00AssetCode = data.z00AssetCode,
                l12CabinetType = data.l12CabinetType,
                l12Supplier = data.l12Supplier,
                l12Location = data.l12Location,
                l12Function = data.l12Function,
                l12Business = data.l12Business,
                l12Serial = data.l12Serial,
                l12AssetCode = data.l12AssetCode,
                r12CabinetType = data.r12CabinetType,
                r12Supplier = data.r12Supplier,
                r12Location = data.r12Location,
                r12Function = data.r12Function,
                r12Business = data.r12Business,
                r12Serial = data.r12Serial,
                r12AssetCode = data.r12AssetCode
            )
        }

        // 驱动配置界面
        composable(NavRoutes.DRIVER_CONFIG) {
            val currentType = savedType ?: com.fcbox.driver.cabinet.model.CabinetType.GENERAL
            DriverConfigScreen(
                cabinetType = currentType.displayName,
                onBackClick = {
                    navController.popBackStack()
                },
                onExitClick = {
                    // 退出到驱动应用主界面
                    navController.navigate(NavRoutes.DRIVER_APP) {
                        popUpTo(NavRoutes.DRIVER_CONFIG) { inclusive = true }
                    }
                }
            )
        }

        // 测试工具界面
        composable(NavRoutes.TEST_TOOL) {
            // 重新获取最新的类型
            val currentType = savedType ?: com.fcbox.driver.cabinet.model.CabinetType.GENERAL
            
            TestToolScreen(
                cabinetType = currentType.displayName,
                onBackClick = {
                    navController.popBackStack()
                },
                onExitClick = {
                    // 退出到驱动应用主界面
                    navController.navigate(NavRoutes.DRIVER_APP) {
                        popUpTo(NavRoutes.TEST_TOOL) { inclusive = true }
                    }
                },
                onFunctionTestClick = {
                    navController.navigate(NavRoutes.FUNCTION_TEST)
                }
            )
        }

        // 功能测试界面
        composable(NavRoutes.FUNCTION_TEST) {
            val currentType = savedType ?: com.fcbox.driver.cabinet.model.CabinetType.GENERAL
            FunctionTestScreen(
                cabinetType = currentType.displayName,
                onBackClick = {
                    navController.popBackStack()
                },
                onTestItemClick = { item ->
                    // TODO: 跳转到具体测试项
                }
            )
        }

        // 固件管理界面
        composable(NavRoutes.FIRMWARE) {
            val currentType = savedType ?: com.fcbox.driver.cabinet.model.CabinetType.GENERAL
            FirmwareScreen(
                cabinetType = currentType.displayName,
                onBackClick = {
                    navController.popBackStack()
                },
                onExitClick = {
                    // 退出到驱动应用主界面
                    navController.navigate(NavRoutes.DRIVER_APP) {
                        popUpTo(NavRoutes.FIRMWARE) { inclusive = true }
                    }
                }
            )
        }
    }
}
