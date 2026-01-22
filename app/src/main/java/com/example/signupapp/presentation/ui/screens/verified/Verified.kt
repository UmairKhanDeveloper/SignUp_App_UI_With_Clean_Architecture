package com.example.signupapp.presentation.ui.screens.verified

import LocalWidth
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.navigation.NavController
import com.example.signupapp.R
import com.example.signupapp.presentation.compoenent.LocalHeight
import com.example.signupapp.presentation.compoenent.LocalPadding
import com.example.signupapp.presentation.compoenent.LocalRadius
import com.example.signupapp.presentation.compoenent.localTextSize
import com.example.signupapp.presentation.component.AppSpace
import com.example.signupapp.presentation.component.LocalSpace

@Composable
fun Verified(navController: NavController) {

    val padding = LocalPadding.current
    val height = LocalHeight.current
    val width = LocalWidth.current
    val radius = LocalRadius.current
    val textSize = localTextSize.current
    val space = LocalSpace.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.white))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding.large),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.verified),
                contentDescription = stringResource(id = R.string.verified_image_desc),
                modifier = Modifier.padding(top = padding.custom161)
            )

            Text(
                text = stringResource(id = R.string.verified_title),
                modifier = Modifier
                    .padding(bottom = space.small)
                    .widthIn(min = width.textFieldMin)
                    .heightIn(min = height.textHeight28),
                fontSize = textSize.text26,
                fontWeight = FontWeight.W700,
                fontFamily = FontFamily(Font(R.font.manropebold)),
                color = colorResource(R.color.black),
                textAlign = TextAlign.Center
            )

            Text(
                text = stringResource(id = R.string.verified_subtitle),
                modifier = Modifier
                    .padding(bottom = space.extraLarge261)
                    .widthIn(min = width.textFieldMin)
                    .heightIn(min = height.textHeight28),
                fontSize = textSize.body,
                fontWeight = FontWeight.W400,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom),
                textAlign = TextAlign.Center
            )

            PrimaryButton(
                text = stringResource(id = R.string.back_to_login),
                backgroundColor = colorResource(R.color.green_transparent),
                textColor = colorResource(R.color.white),
                width = width.buttonMin,
                height = height.button,
                radius = radius.roundedLarge,
                textSize = textSize.button,
                onClick = { navController.navigateUp() },
                space = space
            )
        }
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
    onClick: () -> Unit,
    space: AppSpace
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .padding(bottom = space.space15)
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
