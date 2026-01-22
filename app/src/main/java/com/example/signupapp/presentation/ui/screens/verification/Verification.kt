package com.example.signupapp.presentation.ui.screens.verification

import AppWidth
import LocalWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.signupapp.R
import com.example.signupapp.presentation.compoenent.AppHeight
import com.example.signupapp.presentation.compoenent.AppRadius
import com.example.signupapp.presentation.compoenent.LocalHeight
import com.example.signupapp.presentation.compoenent.LocalPadding
import com.example.signupapp.presentation.compoenent.LocalRadius
import com.example.signupapp.presentation.compoenent.localTextSize
import com.example.signupapp.presentation.component.AppSpace
import com.example.signupapp.presentation.component.LocalSpace
import com.example.signupapp.presentation.navigation.Screens

@Composable
fun Verification(navController: NavController) {

    val padding = LocalPadding.current
    val height = LocalHeight.current
    val width = LocalWidth.current
    val space = LocalSpace.current
    val radius = LocalRadius.current
    val textSize = localTextSize.current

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

            Text(
                text = stringResource(id = R.string.verification_title),
                modifier = Modifier
                    .padding(top = padding.custom123, bottom = space.small)
                    .widthIn(min = width.textMin199)
                    .heightIn(min = height.textHeight28),
                fontSize = textSize.text26,
                fontWeight = FontWeight.W700,
                fontFamily = FontFamily(Font(R.font.manropebold)),
                color = colorResource(R.color.black),
                textAlign = TextAlign.Center
            )

            Text(
                text = stringResource(id = R.string.verification_subtitle),
                modifier = Modifier
                    .padding(bottom = space.extraLarge30)
                    .widthIn(min = width.textFieldMin)
                    .heightIn(min = height.textHeight28),
                fontSize = textSize.body,
                fontWeight = FontWeight.W400,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom),
                textAlign = TextAlign.Center
            )

            Text(
                text = stringResource(id = R.string.verification_hint),
                modifier = Modifier
                    .padding(bottom = space.small)
                    .widthIn(min = width.textFieldMin)
                    .heightIn(min = height.textHeight),
                fontSize = textSize.body,
                fontWeight = FontWeight.W400,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom),
                textAlign = TextAlign.Start
            )

            OtpBoxesCustom(height = height, width = width, radius = radius, space = space)

            PrimaryButton(
                text = stringResource(id = R.string.verify_button),
                backgroundColor = colorResource(R.color.green_transparent),
                textColor = colorResource(R.color.white),
                width = width.buttonMin,
                height = height.button,
                radius = radius.roundedLarge,
                textSize = textSize.button,
                onClick = { navController.navigate(Screens.Verified.route) },
                space = space
            )

            Text(
                text = buildAnnotatedString {
                    append(stringResource(id = R.string.didnt_receive))
                    withStyle(
                        SpanStyle(color = colorResource(R.color.green_transparent))
                    ) {
                        append(" ${stringResource(id = R.string.resend)}")
                    }
                },
                fontSize = textSize.body,
                fontWeight = FontWeight.W400,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom),
                modifier = Modifier.padding(top = space.small)
            )
        }
    }
}


@Composable
fun OtpBoxesCustom(
    height: AppHeight,
    width: AppWidth,
    radius: AppRadius,
    space: AppSpace
) {

    val otpValues = remember { List(6) { mutableStateOf("") } }
    val focusRequesters = remember { List(6) { FocusRequester() } }
    val keyboardController = LocalSoftwareKeyboardController.current

    Row(
        modifier = Modifier.padding(bottom = space.extraLarge304),
        horizontalArrangement = Arrangement.spacedBy(space.small),
        verticalAlignment = Alignment.CenterVertically
    ) {

        otpValues.forEachIndexed { index, state ->

            val boxSizeWidth: Dp = width.width32
            val boxSizeHeight: Dp = height.textField

            Box(
                modifier = Modifier
                    .size(width = boxSizeWidth, height = boxSizeHeight)
                    .background(
                        color = colorResource(R.color.gray_transparent_32),
                        shape = radius.roundedSmall
                    )
                    .border(
                        width = width.width1,
                        color = colorResource(R.color.gray_transparent_32),
                        shape = radius.roundedSmall
                    )
                    .clickable { focusRequesters[index].requestFocus() },
                contentAlignment = Alignment.Center
            ) {

                BasicTextField(
                    value = state.value,
                    onValueChange = { newValue ->
                        if (newValue.length <= 1 && newValue.all { it.isDigit() }) {
                            state.value = newValue

                            if (newValue.isNotEmpty() && index < otpValues.lastIndex) {
                                focusRequesters[index + 1].requestFocus()
                            }

                            if (index == otpValues.lastIndex && newValue.isNotEmpty()) {
                                keyboardController?.hide()
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    cursorBrush = SolidColor(Color.Black),
                    textStyle = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color.Black
                    ),
                    modifier = Modifier
                        .fillMaxSize()
                        .focusRequester(focusRequesters[index]),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            innerTextField()
                        }
                    }
                )
            }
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
