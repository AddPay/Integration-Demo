package com.addpayafrica.p2p.views

import android.annotation.SuppressLint
import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.addpayafrica.p2p.R
import com.addpayafrica.p2p.ui.theme.PaleBlue
import com.addpayafrica.p2p.util.FloatingToolbar
import com.addpayafrica.p2p.util.P2PFeatureCard
import com.addpayafrica.p2p.util.PaymentOptionDialog
import com.addpayafrica.p2p.util.TransactionResultDialog
import com.addpayafrica.p2p.util.launchCashierApp

@SuppressLint("ContextCastToActivity")
@Composable
fun HomeScreen(navController: NavController) {

    val context = LocalContext.current
    val activity = context as? Activity
    var showPaymentDialog by remember { mutableStateOf(false) }

    // State for the Result Dialog
    var showResultDialog by remember { mutableStateOf(false) }
    var resultData by remember { mutableStateOf(Pair("Result", "Message")) }
    var isSuccess by remember { mutableStateOf(false) }

    //  Define the Result Launcher at the top level
    val transactionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val data = result.data
        val resultCode = data?.getStringExtra("result")
        val msg = data?.getStringExtra("resultMsg") ?: "Unknown Error"

        // Update state based on Wiseasy response
        isSuccess = (resultCode == "00")
        resultData = if (isSuccess) {
            Pair("Payment Successful", "Thank you!")
        } else {
            Pair("Transaction Failed", msg)
        }
        showResultDialog = true
    }

    //Box to layer the image behind the Scaffold
    Box(modifier = Modifier.fillMaxSize()) {


        //The Background Image
        Image(
            painter = painterResource(id = R.drawable.background), // static image here
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop, // This ensures it fills the screen
            alignment = Alignment.Center,
            alpha = 0.5f // Optional: makes the image subtle so text is readable
        )

        Scaffold(
            // background color
            containerColor = PaleBlue,
            topBar = {
                FloatingToolbar(
                    appName = "P2P",
                    onCloseClick = { activity?.finish() } // Closes the activity
                )

            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                // The new Feature Card
                P2PFeatureCard(
                    onCardClick = { showPaymentDialog = true },
                    onButtonClick = { showPaymentDialog = true }
                )

                if (showPaymentDialog) {
                    PaymentOptionDialog(
                        onDismiss = { showPaymentDialog = false },
                        onOptionSelected = { selectedMode ->
                            showPaymentDialog = false // Close the dialog
                            // START THE PAYMENT PROCESS
                            launchCashierApp(
                                context = context,
                                amount = 5.0, // Replace with your dynamic amount
                                paymentOption = selectedMode, // "CARD" or "SCANQR"
                                launcher = transactionLauncher
                            )
                        }
                    )
                }

                // Show the Result Dialog when triggered
                if (showResultDialog) {
                    TransactionResultDialog(
                        title = resultData.first,
                        message = resultData.second,
                        isSuccess = isSuccess,
                        onDismiss = { showResultDialog = false }
                    )
                }

            }
        }

    }
}