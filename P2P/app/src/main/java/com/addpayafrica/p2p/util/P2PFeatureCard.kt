package com.addpayafrica.p2p.util

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.addpayafrica.p2p.R
import com.addpayafrica.p2p.ui.theme.LightBlue
import com.addpayafrica.p2p.ui.theme.P2P_Navy
import com.addpayafrica.p2p.ui.theme.white

@Composable
fun P2PFeatureCard(
    onCardClick: () -> Unit,
    onButtonClick: () -> Unit // This is passed from HomeScreen
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp, start = 16.dp, end = 16.dp)
            .height(350.dp)
            //.padding(16.dp)
            .clickable { onCardClick() }, // Makes the entire card clickable
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = white),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp) // Increased padding for a better look
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // The Image from your assets
            Image(
                painter = painterResource(id = R.drawable.image),
                contentDescription = "P2P Illustration",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "Only R5",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = P2P_Navy
            )

            Spacer(modifier = Modifier.height(24.dp))

            BeautifulGradientButton(
                text = "Click To Pay",
                onClick = onButtonClick
            )

        }
    }
}
