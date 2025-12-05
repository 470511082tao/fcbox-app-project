package com.fcbox.driver.cabinet.utils

import android.content.Context
import com.fcbox.driver.cabinet.model.CabinetType

object PreferenceUtils {
    private const val PREF_NAME = "driver_prefs"
    private const val KEY_CABINET_TYPE = "cabinet_type"

    fun saveCabinetType(context: Context, type: CabinetType) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_CABINET_TYPE, type.displayName)
            .apply()
    }

    fun getCabinetType(context: Context): CabinetType? {
        val typeName = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_CABINET_TYPE, null) ?: return null
        return CabinetType.fromDisplayName(typeName)
    }
    
    fun clearCabinetType(context: Context) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_CABINET_TYPE)
            .apply()
    }
}

