package com.example.signupapp.presentation.ui.screens.register

import AppWidth
import LocalWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.navigation.NavController
import com.example.signupapp.presentation.compoenent.AppHeight
import com.example.signupapp.presentation.compoenent.AppRadius
import com.example.signupapp.presentation.compoenent.AppTextSize
import com.example.signupapp.presentation.compoenent.LocalHeight
import com.example.signupapp.presentation.compoenent.LocalPadding
import com.example.signupapp.presentation.compoenent.LocalRadius
import com.example.signupapp.presentation.compoenent.localTextSize
import com.example.signupapp.presentation.component.AppSpace
import com.example.signupapp.presentation.component.LocalSpace
import com.example.signupapp.presentation.navigation.Screens

@Composable
fun Register(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val padding = LocalPadding.current
    val height = LocalHeight.current
    val width = LocalWidth.current
    val space = LocalSpace.current
    val radius = LocalRadius.current
    val textSize = localTextSize.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(com.example.signupapp.R.color.white))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding.large),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = stringResource(com.example.signupapp.R.string.register),
                modifier = Modifier
                    .padding(top = padding.custom123, bottom = space.small)
                    .width(width.textWidth),
                fontSize = textSize.text26,
                fontWeight = FontWeight.W700,
                fontFamily = FontFamily(Font(com.example.signupapp.R.font.manropebold)),
                color = colorResource(com.example.signupapp.R.color.black),
                textAlign = TextAlign.Center
            )

            Text(
                text = stringResource(com.example.signupapp.R.string.create_account),
                modifier = Modifier
                    .padding(bottom = space.space13)
                    .heightIn(min =height.textHeight)
                    .widthIn(width.textMin),
                fontSize = textSize.small,
                fontFamily = FontFamily(Font(com.example.signupapp.R.font.manroperegular)),
                color = colorResource(com.example.signupapp.R.color.gray_custom),
                textAlign = TextAlign.Center
            )

            AuthTextField(
                value = name,
                placeholder = stringResource(com.example.signupapp.R.string.full_name),
                modifier = Modifier.padding(bottom = space.space13),
                onValueChange = { name = it },
                radius = radius,
                width = width,
                height = height,
                textSize = textSize
            )

            AuthTextField(
                value = email,
                placeholder = stringResource(com.example.signupapp.R.string.email_address),
                modifier = Modifier.padding(bottom = space.space13),
                onValueChange = { email = it },
                radius = radius,
                width = width,
                height = height,
                textSize = textSize
            )

            AuthTextField(
                value = password,
                placeholder = stringResource(com.example.signupapp.R.string.password),
                modifier = Modifier.padding(bottom = space.space13),
                onValueChange = { password = it },
                radius = radius,
                width = width,
                height = height,
                textSize = textSize
            )

            AuthTextField(
                value = confirmPassword,
                placeholder = stringResource(com.example.signupapp.R.string.confirm_password),
                modifier = Modifier.padding(bottom = space.space9),
                onValueChange = { confirmPassword = it },
                radius = radius,
                width = width,
                height = height,
                textSize = textSize
            )

            Text(
                text = buildAnnotatedString {
                    append(stringResource(com.example.signupapp.R.string.terms_prefix) + " ")

                    withStyle(
                        SpanStyle(
                            color = colorResource(com.example.signupapp.R.color.black),
                            fontWeight = FontWeight.W700
                        )
                    ) {
                        append(stringResource(com.example.signupapp.R.string.terms_title) + "\n")
                        append(stringResource(com.example.signupapp.R.string.terms_subtitle))
                    }
                },
                modifier = Modifier
                    .padding(bottom = space.space66)
                    .heightIn(min = height.textHeight28)
                    .widthIn(min = width.textMin199),
                fontSize = textSize.body,
                fontFamily = FontFamily(Font(com.example.signupapp.R.font.manroperegular)),
                color = colorResource(com.example.signupapp.R.color.gray_custom),
                textAlign = TextAlign.Center
            )

            PrimaryButton(
                text = stringResource(com.example.signupapp.R.string.sign_up),
                backgroundColor = colorResource(com.example.signupapp.R.color.green_transparent),
                textColor = colorResource(com.example.signupapp.R.color.white),
                onClick = { navController.navigate(Screens.Verification.route) },
                appWidth = width,
                appHeight = height,
                radius = radius,
                appSpace = space,
                fontSize = textSize
            )

            Text(
                text = buildAnnotatedString {
                    append(stringResource(com.example.signupapp.R.string.already_account) + " ")
                    withStyle(
                        SpanStyle(
                            color = colorResource(com.example.signupapp.R.color.green_transparent)
                        )
                    ) {
                        append(stringResource(com.example.signupapp.R.string.login))
                    }
                },
                fontSize = textSize.body,
                fontFamily = FontFamily(Font(com.example.signupapp.R.font.manroperegular)),
                color = colorResource(com.example.signupapp.R.color.gray_custom)
            )
        }
    }
}



@Composable
private fun AuthTextField(
    value: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    onValueChange: (String) -> Unit,
    radius: AppRadius,
    width: AppWidth,
    height: AppHeight,
    textSize: AppTextSize
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                fontSize = textSize.body,
                fontFamily = FontFamily(Font(com.example.signupapp.R.font.manroperegular)),
                color = colorResource(com.example.signupapp.R.color.gray_custom)
            )
        },
        modifier = modifier
            .clip(radius.roundedSmall)
            .widthIn(min = width.textFieldMin)
            .heightIn(min = height.textField),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = colorResource(com.example.signupapp.R.color.gray_transparent_32),
            unfocusedContainerColor = colorResource(com.example.signupapp.R.color.gray_transparent_32),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}


@Composable
private fun PrimaryButton(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    onClick: () -> Unit,
    appWidth: AppWidth,
    appHeight: AppHeight,
    radius: AppRadius,
    appSpace: AppSpace,
    fontSize: AppTextSize
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .padding(bottom = appSpace.space15)
            .widthIn(min = appWidth.buttonMin)
            .heightIn(min = appHeight.textHeight28),
        shape = radius.roundedLarge,
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
    ) {
        Text(
            text = text,
            fontSize = fontSize.button,
            fontWeight = FontWeight.W700,
            color = textColor,
            fontFamily = FontFamily(Font(com.example.signupapp.R.font.manropeextrabold))
        )
    }
}