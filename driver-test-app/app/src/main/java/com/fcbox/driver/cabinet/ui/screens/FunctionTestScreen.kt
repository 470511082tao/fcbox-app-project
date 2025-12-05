package com.fcbox.driver.cabinet.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FunctionTestScreen(
    cabinetType: String,
    onBackClick: () -> Unit,
    onTestItemClick: (String) -> Unit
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
                            text = "功能测试",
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
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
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
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // 格口类
            TestCategorySection(
                title = "格口类",
                items = listOf(
                    "格口开门测试", "单柜所有锁开关测试", "快速开指定格口测试", "面板锁功能测试"
                ),
                onItemClick = onTestItemClick
            )

            Divider()

            // 设备类
            TestCategorySection(
                title = "设备类",
                items = listOf(
                    "摄像头测试", "扫描头测试", "打印机测试", "灯箱测试", "声音测试",
                    "屏幕测试", "电表测试", "风扇测试", "温度传感器测试", "加热器测试"
                ),
                onItemClick = onTestItemClick
            )

            Divider()

            // 通讯类
            TestCategorySection(
                title = "通讯类",
                items = listOf(
                    "4G模块测试", "PING测试"
                ),
                onItemClick = onTestItemClick
            )

            Divider()

            // 整机类
            TestCategorySection(
                title = "整机类",
                items = listOf(
                    "读取资产编码测试", "读取固件版本", "柜体重启测试", "自动化测试", "APP升级测试"
                ),
                onItemClick = onTestItemClick
            )
        }
    }
}

@Composable
fun TestCategorySection(
    title: String,
    items: List<String>,
    onItemClick: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // 使用 FlowRow 或者简单的自定义 Grid 布局来展示卡片
        // 由于 LazyVerticalGrid 不能嵌套在 verticalScroll 中，我们手动计算行布局
        // 或者直接使用简单的 Column + Row 组合
        
        // 这里简单起见，每行显示2个
        val rows = items.chunked(2)
        rows.forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach { item ->
                    TestItemCard(
                        text = item,
                        onClick = { onItemClick(item) },
                        modifier = Modifier.weight(1f)
                    )
                }
                // 如果最后一行只有一个，添加一个空的占位符以保持对齐
                if (rowItems.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestItemCard(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.height(64.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(8.dp) // 添加圆角样式统一
    ) {
        Box(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

