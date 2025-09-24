package com.myhaki.myhaki.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.myhaki.myhaki.R
import com.myhaki.myhaki.viewmodel.DetaineeViewModel
import com.myhaki.myhaki.viewmodel.LocalDetaineeViewModel


@Composable
fun SuccessScreen(
    navController: NavController
) {
    val viewModel = LocalDetaineeViewModel.current

    val selectedLanguage = viewModel.selectedLanguage


    val strings = if (selectedLanguage == "Eng") mapOf(
        "successTitle" to "Success!",
        "successMessage" to "Your case has been successfully submitted. We will notify you shortly on the coming steps"
    ) else mapOf(
        "successTitle" to "Imekamilika!",
        "successMessage" to "Kesi yako imetumwa kwa mafanikio. Tutakujulisha hivi karibuni hatua zinazofuata"
    )


    Box(
        modifier = Modifier.fillMaxSize()
    ) {


        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.arrowleft),
                contentDescription = "back to home",
                modifier = Modifier
                    .size(70.dp)
                    .align(Alignment.CenterEnd)
                    .offset(-10.dp,50.dp)
                        .clickable {
                            navController.navigate("home_route")
                        }
            )}

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(200.dp))

            Box(
                modifier = Modifier
                    .size(160.dp)
                    .clip(CircleShape)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.hammer),
                    contentDescription = "Gavel with checkmark",
                    modifier = Modifier.fillMaxSize()
                )
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Success",
                    tint = Color.White,
                    modifier = Modifier
                        .size(80.dp)
                        .align(Alignment.Center)
                )
            }

            Spacer(Modifier.height(32.dp))

            Text(
                text = strings["successTitle"] ?: "Success!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(18.dp))

            Text(
                text = strings["successMessage"] ?: "Your case has been successfully submitted. We will notify you shortly on the coming steps",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
        }

        Image(
            painter = painterResource(id = R.drawable.bottomdesign),
            contentDescription = "Bottom waves",
            modifier = Modifier
                .fillMaxSize()
                .offset(0.dp,
                    400.dp)

        )
    }
}

