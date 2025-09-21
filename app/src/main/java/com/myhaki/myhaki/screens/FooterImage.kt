package com.myhaki.myhaki.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.myhaki.myhaki.R

@Composable
fun FooterImage(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.BottomCenter
    ) {
        Image(
            painter = painterResource(id = R.drawable.footer),
            contentDescription = "Footer",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp) // Try 180.dp or bigger, tweak as needed!
        )
    }
}