package com.fcbox.driver.cabinet.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 资产查阅界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssetQueryScreen(
    cabinetType: String,
    onBackClick: () -> Unit,
    onExitClick: () -> Unit,
    onModifyClick: () -> Unit,
    // 资产信息
    cabinetSpec: String = "1拖3",
    // Z00主柜信息
    z00CabinetType: String = "1-主柜",
    z00Supplier: String = "01-智莱",
    z00Location: String = "2-室外",
    z00Function: String = "00-智能柜",
    z00Business: String = "02-智能柜III",
    z00Serial: String = "0000184",
    z00AssetCode: String = "101200020000184",
    // L12副柜信息
    l12CabinetType: String = "2-副柜",
    l12Supplier: String = "01-智莱",
    l12Location: String = "2-室外",
    l12Function: String = "00-智能柜",
    l12Business: String = "02-智能柜III",
    l12Serial: String = "0000185",
    l12AssetCode: String = "101200020000185",
    // R12副柜信息
    r12CabinetType: String = "2-副柜",
    r12Supplier: String = "01-智莱",
    r12Location: String = "2-室外",
    r12Function: String = "00-智能柜",
    r12Business: String = "02-智能柜III",
    r12Serial: String = "0000186",
    r12AssetCode: String = "101200020000186"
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
                            text = "资产查阅",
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 100.dp)
            ) {
                // 资产信息
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "资产信息",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        AssetInfoRow("柜机规格", cabinetSpec)
                    }
                }

                Divider(modifier = Modifier.padding(horizontal = 16.dp))

                // Z00主柜
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Z00主柜",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        AssetInfoRow("主副柜", z00CabinetType)
                        AssetInfoRow("柜机供应商", z00Supplier)
                        AssetInfoRow("室内外", z00Location)
                        AssetInfoRow("柜机功能", z00Function)
                        AssetInfoRow("业务种类", z00Business)
                        AssetInfoRow("流水号", z00Serial)
                        AssetInfoRow("资产编码", z00AssetCode)
                    }
                }

                Divider(modifier = Modifier.padding(horizontal = 16.dp))

                // L12副柜
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "L12副柜",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        AssetInfoRow("主副柜", l12CabinetType)
                        AssetInfoRow("柜机供应商", l12Supplier)
                        AssetInfoRow("室内外", l12Location)
                        AssetInfoRow("柜机功能", l12Function)
                        AssetInfoRow("业务种类", l12Business)
                        AssetInfoRow("流水号", l12Serial)
                        AssetInfoRow("资产编码", l12AssetCode)
                    }
                }

                Divider(modifier = Modifier.padding(horizontal = 16.dp))

                // R12副柜
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "R12副柜",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        AssetInfoRow("主副柜", r12CabinetType)
                        AssetInfoRow("柜机供应商", r12Supplier)
                        AssetInfoRow("室内外", r12Location)
                        AssetInfoRow("柜机功能", r12Function)
                        AssetInfoRow("业务种类", r12Business)
                        AssetInfoRow("流水号", r12Serial)
                        AssetInfoRow("资产编码", r12AssetCode)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            // 悬浮的修改按钮
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onModifyClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "修改",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun AssetInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

