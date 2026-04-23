package com.addpayafrica.p2p.util

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.result.ActivityResult
import org.json.JSONObject
import java.util.UUID

// FUNCTION 1: Triggers the external Wiseasy App
@SuppressLint("ResourceType")
fun launchCashierApp(
    context: Context,
    amount: Double,
    paymentOption: String,
    launcher: ManagedActivityResultLauncher<Intent, ActivityResult>
) {

    val appId = "wzab61cd18365947ec"
    val transType = "SALE"
    val version = "A01"
    val pkg = "com.wiseasy.cashier"
    val actionName = "com.wiseasy.transaction.call"

    val intent = Intent().apply {
        setPackage(pkg)
        action = actionName
        putExtra("version", version)
        putExtra("appId", appId)
        putExtra("transType", transType)
    }

    val jsonObject = JSONObject().apply {
        put("businessOrderNo", UUID.randomUUID().toString())
        put("amt", convertAmountToRands(amount))
        put("paymentScenario", paymentOption)

        if (paymentOption == "SCANQR") {
            put("paymentMethod", "ScanToPay")
        }
    }

    intent.putExtra("transData", jsonObject.toString())
    launcher.launch(intent)
}

private fun convertAmountToRands(amount: Double): Double {//Multiply each and very number by 100 to get the rand value
    return amount * 100.00
}