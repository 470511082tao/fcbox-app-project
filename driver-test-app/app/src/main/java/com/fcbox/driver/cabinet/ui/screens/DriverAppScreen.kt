package com.fcbox.driver.cabinet.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Upgrade
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 丰巢驱动应用界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverAppScreen(
    cabinetType: String,
    onBackClick: () -> Unit,
    onFlashClick: () -> Unit,
    onConfigClick: () -> Unit,
    onTestToolClick: () -> Unit,
    onFirmwareClick: () -> Unit,
    onChangeTypeClick: () -> Unit,
    onAutoDipSwitchClick: () -> Unit = {},
    onHardwareCheckClick: () -> Unit = {}
) {
    var showMenu by remember { mutableStateOf(false) }

    // 根据柜机类型过滤显示功能
    val showAutoDipSwitch = cabinetType == "驿站柜类型（智能柜5）"
    val showFlash = cabinetType == "快递柜通用类型"
    val showFirmware = cabinetType == "快递柜通用类型" || cabinetType == "驿站柜类型（智能柜5）"
    val showHardwareCheck = cabinetType == "快递柜通用类型" || cabinetType == "驿站柜类型（智能柜5）"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "丰巢驱动",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Surface(
                            color = Color(0xFFFFD700), // 醒目的金色背景
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = cabinetType,
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.Black, // 黑色文字对比度高
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp, // 调大字号
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { showMenu = !showMenu }) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "设置"
                        )
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("选择柜机类型") },
                            onClick = {
                                showMenu = false
                                onChangeTypeClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("退出") },
                            onClick = {
                                showMenu = false
                                onBackClick()
                            }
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
            // 驱动配置功能卡片 (所有类型都有)
            LargeFunctionCard(
                title = "驱动配置",
                description = "配置锁板及其他设备参数",
                icon = Icons.Default.Build,
                onClick = onConfigClick,
                modifier = Modifier.fillMaxWidth()
            )

            // 资产烧录功能卡片 (仅快递柜通用类型)
            if (showFlash) {
                LargeFunctionCard(
                    title = "资产烧录",
                    description = "生成资产编码并烧录",
                    icon = Icons.Default.Storage,
                    onClick = onFlashClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // 测试工具功能卡片 (所有类型都有)
            LargeFunctionCard(
                title = "测试工具",
                description = "硬件测试及整机检测",
                icon = Icons.Default.Science,
                onClick = onTestToolClick,
                modifier = Modifier.fillMaxWidth()
            )

            // 固件管理功能卡片
            if (showFirmware) {
                LargeFunctionCard(
                    title = "固件管理",
                    description = "固件版本查看与升级",
                    icon = Icons.Default.Upgrade,
                    onClick = onFirmwareClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // 自动拨码功能卡片 (仅驿站柜类型)
            if (showAutoDipSwitch) {
                LargeFunctionCard(
                    title = "自动拨码",
                    description = "一键配置设备拨码",
                    icon = Icons.Default.Tune,
                    onClick = onAutoDipSwitchClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // 硬件检测功能卡片
            if (showHardwareCheck) {
                LargeFunctionCard(
                    title = "硬件检测",
                    description = "整机硬件状态全面检测",
                    icon = Icons.Default.Memory,
                    onClick = onHardwareCheckClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }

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

/**
 * 大功能卡片
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LargeFunctionCard(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 图标
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            // 文字信息
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // 箭头
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

