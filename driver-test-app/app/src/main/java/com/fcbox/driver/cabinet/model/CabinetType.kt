package com.fcbox.driver.cabinet.model

enum class CabinetType(val displayName: String) {
    GENERAL("快递柜通用类型"),
    STATION("驿站柜类型（智能柜5）"),
    SENDING_BOX("寄件盒类型"),
    SAMPLING("派样柜类型");

    companion object {
        fun fromDisplayName(name: String): CabinetType? {
            return values().find { it.displayName == name }
        }
    }
}

