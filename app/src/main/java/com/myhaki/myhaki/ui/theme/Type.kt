package com.myhaki.myhaki.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.myhaki.myhaki.R

val PoppinsFont = FontFamily(
    Font(R.font.poppinsregular, FontWeight.Normal),
    Font(R.font.poppinsbold, FontWeight.Bold),
    Font(R.font.poppinsextrabold, FontWeight.ExtraBold)
)
val MyHakiTypography = Typography(
    bodyLarge = TextStyle(
        fontFamily = PoppinsFont,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    titleLarge = TextStyle(
        fontFamily = PoppinsFont,
        fontSize = 32.sp,
        fontWeight = FontWeight.Normal
    ),
    titleMedium = TextStyle(
        fontFamily = PoppinsFont,
        fontSize = 28.sp,
        fontWeight = FontWeight.Medium
    ),
    titleSmall = TextStyle(
        fontFamily = PoppinsFont,
        fontSize = 24.sp
    ),
    labelSmall = TextStyle(
        fontFamily = PoppinsFont,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    ),
    labelMedium = TextStyle(
        fontFamily = PoppinsFont,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium
    )
)