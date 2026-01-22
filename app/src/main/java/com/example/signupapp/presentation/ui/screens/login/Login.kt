package com.example.signupapp.presentation.ui.screens.login

import AppWidth
import LocalWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.withStyle
import androidx.navigation.NavController
import com.example.signupapp.R
import com.example.signupapp.presentation.compoenent.AppHeight
import com.example.signupapp.presentation.compoenent.AppPadding
import com.example.signupapp.presentation.compoenent.AppRadius
import com.example.signupapp.presentation.compoenent.AppTextSize
import com.example.signupapp.presentation.compoenent.LocalHeight
import com.example.signupapp.presentation.compoenent.LocalPadding
import com.example.signupapp.presentation.compoenent.LocalRadius
import com.example.signupapp.presentation.compoenent.localTextSize
import com.example.signupapp.presentation.component.LocalSpace
import com.example.signupapp.presentation.navigation.Screens

@Composable
fun Login(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val padding = LocalPadding.current
    val height = LocalHeight.current
    val width = LocalWidth.current
    val space = LocalSpace.current
    val radius = LocalRadius.current
    val textSize = localTextSize.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.white))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = stringResource(R.string.welcome_back),
                modifier = Modifier.padding(top = padding.custom208),
                fontSize = textSize.heading,
                fontWeight = FontWeight.W700,
                fontFamily = FontFamily(Font(R.font.manropeextrabold)),
                color = colorResource(R.color.black)
            )

            Text(
                text = stringResource(R.string.loginAccount),
                modifier = Modifier.padding(bottom = space.medium),
                fontSize = textSize.body,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom)
            )

            AuthTextField(
                value = email,
                placeholder = stringResource(R.string.email_address),
                modifier = Modifier.padding(bottom = space.medium),
                onValueChange = { email = it },
                padding = padding,
                width = width,
                height = height,
                radius = radius,
                textSize = textSize
            )

            AuthTextField(
                value = password,
                placeholder = stringResource(R.string.password),
                modifier = Modifier.padding(bottom = space.small),
                onValueChange = { password = it },
                padding = padding,
                width = width,
                height = height,
                radius = radius,
                textSize = textSize
            )

            Text(
                text = stringResource(R.string.forgot_password),
                modifier = Modifier.padding(
                    start = padding.custom178,
                    end = padding.large,
                    bottom = space.extraLarge
                ),
                fontSize = textSize.body,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom)
            )
            Button(
                onClick = { navController.navigate(Screens.Register.route) },
                modifier = Modifier
                    .padding(top = space.medium)
                    .widthIn(min = width.buttonMin)
                    .heightIn(min = height.button),
                shape = radius.roundedLarge,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.green_transparent)
                )
            ) {
                Text(
                    text = stringResource(R.string.login),
                    fontSize = textSize.button,
                    fontWeight = FontWeight.W700,
                    fontFamily = FontFamily(Font(R.font.manroperegular)),
                    color = colorResource(R.color.white)
                )
            }
            Text(
                text = buildAnnotatedString {
                    append(stringResource(R.string.no_account))
                    withStyle(
                        SpanStyle(color = colorResource(R.color.green_transparent))
                    ) {
                        append(" Sign up")
                    }
                },
                modifier = Modifier.padding(top = space.small),
                fontSize = textSize.body,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom)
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
    padding: AppPadding,
    width: AppWidth,
    height: AppHeight,
    radius: AppRadius,
    textSize: AppTextSize
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                fontSize = textSize.body,
                fontFamily = FontFamily(Font(R.font.manroperegular)),
                color = colorResource(R.color.gray_custom)
            )
        },
        modifier = modifier
            .clip(radius.roundedSmall)
            .padding(start = padding.large, end = padding.large)
            .widthIn(min = width.textFieldMin)
            .heightIn(min = height.textField),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = colorResource(R.color.gray_transparent_32),
            unfocusedContainerColor = colorResource(R.color.gray_transparent_32),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}
