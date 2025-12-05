package com.fcbox.appmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fcbox.appmanager.navigation.NavRoutes
import com.fcbox.appmanager.ui.screens.AppListScreen
import com.fcbox.appmanager.ui.theme.FCBoxAppManagerTheme
import com.fcbox.appmanager.viewmodel.AppManagerViewModel

/**
 * 主Activity
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FCBoxAppManagerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FCBoxAppManagerApp()
                }
            }
        }
    }
}

/**
 * 主应用组件
 */
@Composable
fun FCBoxAppManagerApp() {
    val navController = rememberNavController()
    val viewModel: AppManagerViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.APP_LIST
    ) {
        // 应用列表界面
        composable(NavRoutes.APP_LIST) {
            val context = LocalContext.current
            AppListScreen(
                onAppClick = { appId ->
                    // 应用点击处理（可后续添加更多应用的路由）
                },
                onDownloadWithVersion = { appId, versionType ->
                    viewModel.downloadApp(context, appId, versionType)
                },
                onUpdateWithContext = { appId ->
                    viewModel.updateApp(context, appId)
                },
                viewModel = viewModel
            )
        }
    }
}

