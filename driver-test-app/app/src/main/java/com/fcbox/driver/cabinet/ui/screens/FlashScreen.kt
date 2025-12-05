package com.fcbox.driver.cabinet.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.text.style.TextAlign

/**
 * 烧录界面 - 第一步 规格设置
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashScreen(
    cabinetType: String,
    onBackClick: () -> Unit,
    onExitClick: () -> Unit,
    onComplete: (
        cabinetSpec: String,
        z00CabinetType: String,
        z00Supplier: String,
        z00Location: String,
        z00Function: String,
        z00Business: String,
        z00Serial: String,
        z00AssetCode: String,
        l12CabinetType: String,
        l12Supplier: String,
        l12Location: String,
        l12Function: String,
        l12Business: String,
        l12Serial: String,
        l12AssetCode: String,
        r12CabinetType: String,
        r12Supplier: String,
        r12Location: String,
        r12Function: String,
        r12Business: String,
        r12Serial: String,
        r12AssetCode: String
    ) -> Unit
) {
    var currentStep by remember { mutableStateOf(0) }

    var dial0 by remember { mutableStateOf("Z00") }
    var dial1 by remember { mutableStateOf("L12") }
    var dial2 by remember { mutableStateOf("R12") }

    var expanded0 by remember { mutableStateOf(false) }
    var expanded1 by remember { mutableStateOf(false) }
    var expanded2 by remember { mutableStateOf(false) }

    val options0 = listOf("Z00", "Z01", "Z02", "Z03")
    val options1 = listOf("L10", "L11", "L12", "L13")
    val options2 = listOf("R10", "R11", "R12", "R13")

    var mainCabinetType by remember { mutableStateOf("1-主柜") }
    var mainSupplier by remember { mutableStateOf("01-智莱") }
    var mainLocation by remember { mutableStateOf("2-室外") }
    var mainFunction by remember { mutableStateOf("00-智能柜") }
    var mainBusiness by remember { mutableStateOf("02-智能柜III") }
    var mainSerial by remember { mutableStateOf("00000184") }
    var mainAssetCode by remember { mutableStateOf("101200020000184") }

    var subCabinetTypeL by remember { mutableStateOf("2-副柜") }
    var subSupplierL by remember { mutableStateOf("01-智莱") }
    var subLocationL by remember { mutableStateOf("2-室外") }
    var subFunctionL by remember { mutableStateOf("00-智能柜") }
    var subBusinessL by remember { mutableStateOf("02-智能柜III") }
    var subSerialL by remember { mutableStateOf("00000185") }
    var subAssetCodeL by remember { mutableStateOf("101200020000185") }

    var subCabinetTypeR by remember { mutableStateOf("2-副柜") }
    var subSupplierR by remember { mutableStateOf("01-智莱") }
    var subLocationR by remember { mutableStateOf("2-室外") }
    var subFunctionR by remember { mutableStateOf("00-智能柜") }
    var subBusinessR by remember { mutableStateOf("02-智能柜III") }
    var subSerialR by remember { mutableStateOf("00000186") }
    var subAssetCodeR by remember { mutableStateOf("101200020000186") }

    var showAssetUpdateSuccess by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "烧录",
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
                    IconButton(
                        onClick = {
                            if (currentStep > 0) {
                                // 如果不是第一步，返回上一步
                                currentStep--
                            } else {
                                // 如果是第一步，返回上一页
                                onBackClick()
                            }
                        }
                    ) {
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
            val scrollState = rememberScrollState()
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(
                    text = when (currentStep) {
                        0 -> "规格设置"
                        1 -> "参数设置"
                        else -> "完成烧录"
                    },
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                FlashStepProgress(
                    currentStep = currentStep,
                    steps = listOf("规格设置", "参数设置", "完成烧录")
                )

                Divider()

                when (currentStep) {
                0 -> FlashSpecStep(
                    dial0 = dial0,
                    dial1 = dial1,
                    dial2 = dial2,
                    expanded0 = expanded0,
                    expanded1 = expanded1,
                    expanded2 = expanded2,
                    options0 = options0,
                    options1 = options1,
                    options2 = options2,
                    onDial0ExpandChange = { expanded0 = it },
                    onDial1ExpandChange = { expanded1 = it },
                    onDial2ExpandChange = { expanded2 = it },
                    onDial0Change = { dial0 = it },
                    onDial1Change = { dial1 = it },
                    onDial2Change = { dial2 = it }
                )
                1 -> FlashParameterStep(
                    mainCabinetType = mainCabinetType,
                    onMainCabinetTypeChange = { mainCabinetType = it },
                    mainSupplier = mainSupplier,
                    onMainSupplierChange = { mainSupplier = it },
                    mainLocation = mainLocation,
                    onMainLocationChange = { mainLocation = it },
                    mainFunction = mainFunction,
                    onMainFunctionChange = { mainFunction = it },
                    mainBusiness = mainBusiness,
                    onMainBusinessChange = { mainBusiness = it },
                    mainSerial = mainSerial,
                    onMainSerialChange = { mainSerial = it },
                    mainAssetCode = mainAssetCode,
                    onMainAssetCodeChange = { mainAssetCode = it },
                    subCabinetType = subCabinetTypeL,
                    onSubCabinetTypeChange = { subCabinetTypeL = it },
                    subSupplier = subSupplierL,
                    onSubSupplierChange = { subSupplierL = it },
                    subLocation = subLocationL,
                    onSubLocationChange = { subLocationL = it },
                    subFunction = subFunctionL,
                    onSubFunctionChange = { subFunctionL = it },
                    subBusiness = subBusinessL,
                    onSubBusinessChange = { subBusinessL = it },
                    subSerial = subSerialL,
                    onSubSerialChange = { subSerialL = it },
                    subAssetCode = subAssetCodeL,
                    onSubAssetCodeChange = { subAssetCodeL = it },
                    extraCabinetTitle = "R12副柜",
                    extraCabinetType = subCabinetTypeR,
                    onExtraCabinetTypeChange = { subCabinetTypeR = it },
                    extraSupplier = subSupplierR,
                    onExtraSupplierChange = { subSupplierR = it },
                    extraLocation = subLocationR,
                    onExtraLocationChange = { subLocationR = it },
                    extraFunction = subFunctionR,
                    onExtraFunctionChange = { subFunctionR = it },
                    extraBusiness = subBusinessR,
                    onExtraBusinessChange = { subBusinessR = it },
                    extraSerial = subSerialR,
                    onExtraSerialChange = { subSerialR = it },
                    extraAssetCode = subAssetCodeR,
                    onExtraAssetCodeChange = { subAssetCodeR = it },
                    onUpdateAssetRule = {
                        showAssetUpdateSuccess = true
                    },
                    showAssetUpdateSuccess = showAssetUpdateSuccess
                )
                else -> FlashCompleteStep()
            }

                Spacer(modifier = Modifier.height(120.dp))
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val primaryButtonLabel = when (currentStep) {
                    0 -> "下一步"
                    1 -> "烧录"
                    else -> "完成"
                }

                Button(
                    onClick = {
                        when (currentStep) {
                            0 -> currentStep = 1
                            1 -> currentStep = 2
                            else -> {
                                // 完成烧录，跳转到资产查阅界面
                                onComplete(
                                    "1拖3",
                                    mainCabinetType,
                                    mainSupplier,
                                    mainLocation,
                                    mainFunction,
                                    mainBusiness,
                                    mainSerial,
                                    mainAssetCode,
                                    subCabinetTypeL,
                                    subSupplierL,
                                    subLocationL,
                                    subFunctionL,
                                    subBusinessL,
                                    subSerialL,
                                    subAssetCodeL,
                                    subCabinetTypeR,
                                    subSupplierR,
                                    subLocationR,
                                    subFunctionR,
                                    subBusinessR,
                                    subSerialR,
                                    subAssetCodeR
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = primaryButtonLabel,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun FlashSpecStep(
    dial0: String,
    dial1: String,
    dial2: String,
    expanded0: Boolean,
    expanded1: Boolean,
    expanded2: Boolean,
    options0: List<String>,
    options1: List<String>,
    options2: List<String>,
    onDial0ExpandChange: (Boolean) -> Unit,
    onDial1ExpandChange: (Boolean) -> Unit,
    onDial2ExpandChange: (Boolean) -> Unit,
    onDial0Change: (String) -> Unit,
    onDial1Change: (String) -> Unit,
    onDial2Change: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Text(
            text = "柜机规格  1拖3",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(
                text = "请根据锁板拨码设置柜机柜机位置",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            DipSwitchSelector(
                label = "拨码0",
                value = dial0,
                expanded = expanded0,
                options = options0,
                onExpandedChange = onDial0ExpandChange,
                onSelect = onDial0Change
            )

            DipSwitchSelector(
                label = "拨码1",
                value = dial1,
                expanded = expanded1,
                options = options1,
                onExpandedChange = onDial1ExpandChange,
                onSelect = onDial1Change
            )

            DipSwitchSelector(
                label = "拨码2",
                value = dial2,
                expanded = expanded2,
                options = options2,
                onExpandedChange = onDial2ExpandChange,
                onSelect = onDial2Change
            )
        }
    }
}

@Composable
private fun FlashParameterStep(
    mainCabinetType: String,
    onMainCabinetTypeChange: (String) -> Unit,
    mainSupplier: String,
    onMainSupplierChange: (String) -> Unit,
    mainLocation: String,
    onMainLocationChange: (String) -> Unit,
    mainFunction: String,
    onMainFunctionChange: (String) -> Unit,
    mainBusiness: String,
    onMainBusinessChange: (String) -> Unit,
    mainSerial: String,
    onMainSerialChange: (String) -> Unit,
    mainAssetCode: String,
    onMainAssetCodeChange: (String) -> Unit,
    subCabinetType: String,
    onSubCabinetTypeChange: (String) -> Unit,
    subSupplier: String,
    onSubSupplierChange: (String) -> Unit,
    subLocation: String,
    onSubLocationChange: (String) -> Unit,
    subFunction: String,
    onSubFunctionChange: (String) -> Unit,
    subBusiness: String,
    onSubBusinessChange: (String) -> Unit,
    subSerial: String,
    onSubSerialChange: (String) -> Unit,
    subAssetCode: String,
    onSubAssetCodeChange: (String) -> Unit,
    extraCabinetTitle: String,
    extraCabinetType: String,
    onExtraCabinetTypeChange: (String) -> Unit,
    extraSupplier: String,
    onExtraSupplierChange: (String) -> Unit,
    extraLocation: String,
    onExtraLocationChange: (String) -> Unit,
    extraFunction: String,
    onExtraFunctionChange: (String) -> Unit,
    extraBusiness: String,
    onExtraBusinessChange: (String) -> Unit,
    extraSerial: String,
    onExtraSerialChange: (String) -> Unit,
    extraAssetCode: String,
    onExtraAssetCodeChange: (String) -> Unit,
    onUpdateAssetRule: () -> Unit,
    showAssetUpdateSuccess: Boolean
) {
    val cabinetTypeOptions = listOf("1-主柜", "2-副柜")
    val supplierOptions = listOf("01-智莱", "02-其他")
    val locationOptions = listOf("1-室内", "2-室外")
    val functionOptions = listOf("00-智能柜", "01-零售柜")
    val businessOptions = listOf("01-智能柜II", "02-智能柜III")

    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Text(
            text = "更新资产编码规则",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.End)
        )

        CabinetParameterSection(
            title = "Z00主柜",
            cabinetType = mainCabinetType,
            onCabinetTypeChange = onMainCabinetTypeChange,
            supplier = mainSupplier,
            onSupplierChange = onMainSupplierChange,
            location = mainLocation,
            onLocationChange = onMainLocationChange,
            function = mainFunction,
            onFunctionChange = onMainFunctionChange,
            business = mainBusiness,
            onBusinessChange = onMainBusinessChange,
            supplierOptions = supplierOptions,
            cabinetTypeOptions = cabinetTypeOptions,
            locationOptions = locationOptions,
            functionOptions = functionOptions,
            businessOptions = businessOptions
        ) {
            ParameterTextFieldRow(
                label = "流水号",
                value = mainSerial,
                onValueChange = onMainSerialChange
            )
            ParameterTextFieldRow(
                label = "资产编码",
                value = mainAssetCode,
                onValueChange = onMainAssetCodeChange
            )
        }

        if (showAssetUpdateSuccess) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "资产编码规则更新成功",
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }


        CabinetParameterSection(
            title = "L12副柜",
            cabinetType = subCabinetType,
            onCabinetTypeChange = onSubCabinetTypeChange,
            supplier = subSupplier,
            onSupplierChange = onSubSupplierChange,
            location = subLocation,
            onLocationChange = onSubLocationChange,
            function = subFunction,
            onFunctionChange = onSubFunctionChange,
            business = subBusiness,
            onBusinessChange = onSubBusinessChange,
            supplierOptions = supplierOptions,
            cabinetTypeOptions = cabinetTypeOptions,
            locationOptions = locationOptions,
            functionOptions = functionOptions,
            businessOptions = businessOptions
        ) {
            ParameterTextFieldRow(
                label = "流水号",
                value = subSerial,
                onValueChange = onSubSerialChange
            )
            ParameterTextFieldRow(
                label = "资产编码",
                value = subAssetCode,
                onValueChange = onSubAssetCodeChange
            )
        }

        CabinetParameterSection(
            title = extraCabinetTitle,
            cabinetType = extraCabinetType,
            onCabinetTypeChange = onExtraCabinetTypeChange,
            supplier = extraSupplier,
            onSupplierChange = onExtraSupplierChange,
            location = extraLocation,
            onLocationChange = onExtraLocationChange,
            function = extraFunction,
            onFunctionChange = onExtraFunctionChange,
            business = extraBusiness,
            onBusinessChange = onExtraBusinessChange,
            supplierOptions = supplierOptions,
            cabinetTypeOptions = cabinetTypeOptions,
            locationOptions = locationOptions,
            functionOptions = functionOptions,
            businessOptions = businessOptions
        ) {
            ParameterTextFieldRow(
                label = "流水号",
                value = extraSerial,
                onValueChange = onExtraSerialChange
            )
            ParameterTextFieldRow(
                label = "资产编码",
                value = extraAssetCode,
                onValueChange = onExtraAssetCodeChange
            )
        }
    }
}

@Composable
private fun FlashCompleteStep() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "完成烧录",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "锁板已成功烧录。",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun FlashStepProgress(
    currentStep: Int,
    steps: List<String>
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            steps.forEachIndexed { index, label ->
                val isActive = index == currentStep
                val isCompleted = index < currentStep

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(
                                when {
                                    isActive -> MaterialTheme.colorScheme.primary
                                    isCompleted -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                }
                            )
                            .padding(12.dp)
                    ) {
                        Text(
                            text = (index + 1).toString(),
                            color = if (isActive) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (index != steps.lastIndex) {
                    Box(
                        modifier = Modifier
                            .height(1.dp)
                            .weight(0.6f)
                            .background(MaterialTheme.colorScheme.outlineVariant)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ColumnScope.DipSwitchSelector(
    label: String,
    value: String,
    expanded: Boolean,
    options: List<String>,
    onExpandedChange: (Boolean) -> Unit,
    onSelect: (String) -> Unit
) {
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandedChange,
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = { onSelect(option) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CabinetParameterSection(
    title: String,
    cabinetType: String,
    onCabinetTypeChange: (String) -> Unit,
    supplier: String,
    onSupplierChange: (String) -> Unit,
    location: String,
    onLocationChange: (String) -> Unit,
    function: String,
    onFunctionChange: (String) -> Unit,
    business: String,
    onBusinessChange: (String) -> Unit,
    supplierOptions: List<String>,
    cabinetTypeOptions: List<String>,
    locationOptions: List<String>,
    functionOptions: List<String>,
    businessOptions: List<String>,
    extraContent: (@Composable ColumnScope.() -> Unit)? = null
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        ParameterDropdownRow(
            label = "主副柜",
            value = cabinetType,
            onValueChange = onCabinetTypeChange,
            options = cabinetTypeOptions
        )

        ParameterDropdownRow(
            label = "柜机供应商",
            value = supplier,
            onValueChange = onSupplierChange,
            options = supplierOptions
        )

        ParameterDropdownRow(
            label = "室内外",
            value = location,
            onValueChange = onLocationChange,
            options = locationOptions
        )

        ParameterDropdownRow(
            label = "柜机功能",
            value = function,
            onValueChange = onFunctionChange,
            options = functionOptions
        )

        ParameterDropdownRow(
            label = "业务种类",
            value = business,
            onValueChange = onBusinessChange,
            options = businessOptions
        )

        extraContent?.invoke(this)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ParameterDropdownRow(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    options: List<String>
) {
    var expanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.width(96.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it },
            modifier = Modifier.weight(1f)
        ) {
            OutlinedTextField(
                value = value,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onValueChange(option)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ParameterTextFieldRow(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.width(96.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f)
        )
    }
}

