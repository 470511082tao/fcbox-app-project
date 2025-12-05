package com.fcbox.driver.cabinet.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 驱动配置界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverConfigScreen(
    cabinetType: String,
    onBackClick: () -> Unit,
    onExitClick: () -> Unit,
    onLockBoardClick: () -> Unit = {},
    onHeaterClick: () -> Unit = {},
    onSplitBoardClick: () -> Unit = {},
    onPrinterClick: () -> Unit = {},
    onScannerClick: () -> Unit = {},
    onFanClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "驱动配置",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Surface(
                            color = Color(0xFFFFD700),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = cabinetType,
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "返回"
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = onExitClick
                    ) {
                        Text(
                            text = "退出",
                            color = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 锁板配置功能卡片
            LargeFunctionCard(
                title = "锁板配置",
                description = "锁板参数设置与管理",
                icon = Icons.Default.Lock,
                onClick = onLockBoardClick,
                modifier = Modifier.fillMaxWidth()
            )

            // 加热器配置功能卡片
            LargeFunctionCard(
                title = "加热器配置",
                description = "加热器参数设置与管理",
                icon = Icons.Default.LocalFireDepartment,
                onClick = onHeaterClick,
                modifier = Modifier.fillMaxWidth()
            )

            // 分接板配置功能卡片
            LargeFunctionCard(
                title = "分接板配置",
                description = "分接板参数设置与管理",
                icon = Icons.Default.Extension,
                onClick = onSplitBoardClick,
                modifier = Modifier.fillMaxWidth()
            )

            // 打印机配置功能卡片
            LargeFunctionCard(
                title = "打印机配置",
                description = "打印机参数设置与管理",
                icon = Icons.Default.Print,
                onClick = onPrinterClick,
                modifier = Modifier.fillMaxWidth()
            )

            // 扫描枪配置功能卡片
            LargeFunctionCard(
                title = "扫描枪配置",
                description = "扫描枪参数设置与管理",
                icon = Icons.Default.QrCodeScanner,
                onClick = onScannerClick,
                modifier = Modifier.fillMaxWidth()
            )

            // 风扇配置功能卡片
            LargeFunctionCard(
                title = "风扇配置",
                description = "风扇参数设置与管理",
                icon = Icons.Default.AcUnit,
                onClick = onFanClick,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            // 提示信息
            Text(
                text = "fcbox_driver_cabinet_v1.93.0",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

