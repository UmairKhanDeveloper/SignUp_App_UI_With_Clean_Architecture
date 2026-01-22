package com.example.signupapp.presentation.ui.screens.signup

import AppWidth
import LocalWidth
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.navigation.NavController
import com.example.signupapp.R
import com.example.signupapp.presentation.compoenent.AppHeight
import com.example.signupapp.presentation.compoenent.AppPadding
import com.example.signupapp.presentation.compoenent.AppTextSize
import com.example.signupapp.presentation.compoenent.LocalHeight
import com.example.signupapp.presentation.compoenent.LocalPadding
import com.example.signupapp.presentation.compoenent.LocalRadius
import com.example.signupapp.presentation.compoenent.localTextSize
import com.example.signupapp.presentation.component.LocalSpace
import com.example.signupapp.presentation.navigation.Screens

@Composable
fun SignUp(navController: NavController) {

    val padding = LocalPadding.current
    val height = LocalHeight.current
    val width = LocalWidth.current
    val space = LocalSpace.current
    val radius = LocalRadius.current
    val textSize = localTextSize.current

    Box(modifier = Modifier.fillMaxSize()) {

        BackgroundImage()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding.large),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            SignUpHeading(padding, width, height, textSize)

            Column(verticalArrangement = Arrangement.spacedBy(space.medium)) {

                PrimaryButton(
                    text = stringResource(R.string.sign_up),
                    backgroundColor = colorResource(R.color.white),
                    textColor = colorResource(R.color.black),
                    width = width.buttonMin,
                    height = height.button,
                    radius = radius.roundedLarge,
                    textSize = textSize.button,
                    onClick = {}
                )

                PrimaryButton(
                    text = stringResource(R.string.login),
                    backgroundColor = colorResource(R.color.green_transparent),
                    textColor = colorResource(R.color.white),
                    width = width.buttonMin,
                    height = height.button,
                    radius = radius.roundedLarge,
                    textSize = textSize.button,
                    onClick = {
                        navController.navigate(Screens.Login.route)
                    }
                )
            }
        }
    }
}


@Composable
private fun BackgroundImage() {
    Image(
        painter = painterResource(R.drawable.background),
        contentDescription = null,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun SignUpHeading(
    padding: AppPadding,
    width: AppWidth,
    height: AppHeight,
    textSize: AppTextSize
) {

    val headingStyle = TextStyle(
        fontFamily = FontFamily(Font(R.font.manropeextrabold)),
        fontSize = textSize.heading,
        fontWeight = FontWeight.W800,
        color = colorResource(R.color.white)
    )

    Column(
        modifier = Modifier
            .padding(top = padding.custom104, end = padding.custom61, bottom = padding.custom45)
            .widthIn(max = width.textMin199)
            .heightIn(min = height.logo)
    ) {
        Text(stringResource(R.string.heading_line1), style = headingStyle)
        Text(stringResource(R.string.heading_line2), style = headingStyle)
        Text(stringResource(R.string.heading_line3), style = headingStyle)
    }
}

@Composable
private fun PrimaryButton(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    width: Dp,
    height: Dp,
    radius: RoundedCornerShape,
    textSize: TextUnit,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .widthIn(min = width)
            .heightIn(min = height),
        shape = radius,
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
    ) {
        Text(
            text = text,
            fontSize = textSize,
            fontWeight = FontWeight.W700,
            color = textColor,
            fontFamily = FontFamily(Font(R.font.manropeextrabold))
        )
    }
}
