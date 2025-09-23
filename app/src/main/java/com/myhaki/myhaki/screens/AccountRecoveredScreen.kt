package com.myhaki.myhaki.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.myhaki.myhaki.R
import com.myhaki.myhaki.ui.theme.MyHakiRed
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.ui.theme.MyHakiTypography

@Composable
fun AccountRecoveredScreen(
    onSignIn: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MyHakiRed)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_locked),
                contentDescription = "Lock Question",
                modifier = Modifier
                    .size(250.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(Modifier.height(50.dp))
            Text(
                "Congratulations",
                style = MyHakiTypography.titleLarge,
                color = Color.White
            )
            Spacer(Modifier.height(32.dp))
            Text(
                "Your account has been",
                style = MyHakiTypography.bodyLarge,
                color = Color.White
            )
            Text(
                "successfully recovered.",
                style = MyHakiTypography.bodyLarge,
                color = Color.White
            )
            Spacer(Modifier.height(60.dp))
            Button(
                onClick = onSignIn,
                modifier = Modifier
                    .width(250.dp)
                    .height(50.dp)
                    .align(Alignment.CenterHorizontally),
                colors = ButtonDefaults.buttonColors(containerColor = MyHakiCream)
            ) {
                Text("Sign In",
                    color = Color.White,
                    style = MyHakiTypography.bodyLarge)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAccountRecoveredScreen() {
    AccountRecoveredScreen()
}