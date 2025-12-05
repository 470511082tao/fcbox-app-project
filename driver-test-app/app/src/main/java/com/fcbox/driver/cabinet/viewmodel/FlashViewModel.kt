package com.fcbox.driver.cabinet.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * 烧录数据模型
 */
data class FlashData(
    val cabinetSpec: String = "1拖3",
    val z00CabinetType: String = "1-主柜",
    val z00Supplier: String = "01-智莱",
    val z00Location: String = "2-室外",
    val z00Function: String = "00-智能柜",
    val z00Business: String = "02-智能柜III",
    val z00Serial: String = "0000184",
    val z00AssetCode: String = "101200020000184",
    val l12CabinetType: String = "2-副柜",
    val l12Supplier: String = "01-智莱",
    val l12Location: String = "2-室外",
    val l12Function: String = "00-智能柜",
    val l12Business: String = "02-智能柜III",
    val l12Serial: String = "0000185",
    val l12AssetCode: String = "101200020000185",
    val r12CabinetType: String = "2-副柜",
    val r12Supplier: String = "01-智莱",
    val r12Location: String = "2-室外",
    val r12Function: String = "00-智能柜",
    val r12Business: String = "02-智能柜III",
    val r12Serial: String = "0000186",
    val r12AssetCode: String = "101200020000186"
)

/**
 * 烧录 ViewModel
 */
class FlashViewModel : ViewModel() {
    private val _flashData = MutableStateFlow<FlashData?>(null)
    val flashData: StateFlow<FlashData?> = _flashData.asStateFlow()

    fun saveFlashData(data: FlashData) {
        _flashData.value = data
    }

    fun clearFlashData() {
        _flashData.value = null
    }
}


