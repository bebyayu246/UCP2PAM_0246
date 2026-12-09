
package com.example.ternakku.ui.screen.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.ui.theme.*
import com.example.ternakku.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    loginViewModel: LoginViewModel = viewModel()
) {

    var showRegister by remember {
        mutableStateOf(false)
    }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var confirmPasswordVisible by remember {
        mutableStateOf(false)
    }

    var successMessage by remember {
        mutableStateOf<String?>(null)
    }

    LaunchedEffect(loginViewModel.loginSuccess) {
        if (loginViewModel.loginSuccess) {
            loginViewModel.resetState()
            onLoginSuccess()
        }
    }

    LaunchedEffect(loginViewModel.registerSuccess) {
        if (loginViewModel.registerSuccess) {
            showRegister = false
            successMessage =
                "Registrasi berhasil! Silakan login menggunakan akun Anda."

            // Kosongkan form setelah registrasi
            email = ""
            password = ""
            username = ""
            confirmPassword = ""

            loginViewModel.resetRegisterState()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(horizontal = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "🐄",
            fontSize = 58.sp
        )

        Text(
            text = "TernakKU",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = ForestGreen
        )

        Text(
            text = "Kelola Peternakan Lebih Mudah",
            fontSize = 13.sp,
            color = GrayText
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(155.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = LightSage
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "🌳  🐄  🌳",
                        fontSize = 38.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Peternakan Sehat, Peternak Bahagia",
                        fontSize = 12.sp,
                        color = ForestGreen,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = if (showRegister) "Buat Akun Baru" else "Selamat Datang!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = if (showRegister)
                "Daftarkan akun untuk menggunakan TernakKU"
            else
                "Silakan masuk ke akun TernakKU Anda",
            fontSize = 13.sp,
            color = GrayText,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Pesan registrasi berhasil
        successMessage?.let { pesan ->
            Text(
                text = pesan,
                color = ForestGreen,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        if (showRegister) {

            // Input Username
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Username") },
                placeholder = {
                    Text("Masukkan username Anda")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen,
                    cursorColor = ForestGreen
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Input Email
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    successMessage = null
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email") },
                placeholder = {
                    Text("Masukkan email Anda")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen,
                    cursorColor = ForestGreen
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Input Password
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Password") },
                placeholder = {
                    Text("Minimal 8 karakter")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                visualTransformation =
                    if (passwordVisible)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),
                trailingIcon = {
                    TextButton(
                        onClick = {
                            passwordVisible = !passwordVisible
                        }
                    ) {
                        Text(
                            text = if (passwordVisible) "Sembunyi" else "Lihat",
                            color = ForestGreen,
                            fontSize = 12.sp
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen,
                    cursorColor = ForestGreen
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Konfirmasi Password
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Konfirmasi Password") },
                placeholder = {
                    Text("Ulangi password Anda")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                visualTransformation =
                    if (confirmPasswordVisible)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),
                trailingIcon = {
                    TextButton(
                        onClick = {
                            confirmPasswordVisible =
                                !confirmPasswordVisible
                        }
                    ) {
                        Text(
                            text = if (confirmPasswordVisible)
                                "Sembunyi"
                            else
                                "Lihat",
                            color = ForestGreen,
                            fontSize = 12.sp
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen,
                    cursorColor = ForestGreen
                )
            )

        } else {

            // Input Email Login
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    successMessage = null
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email") },
                placeholder = {
                    Text("Masukkan email Anda")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen,
                    cursorColor = ForestGreen
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Input Password Login
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Password") },
                placeholder = {
                    Text("Masukkan password Anda")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                visualTransformation =
                    if (passwordVisible)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),
                trailingIcon = {
                    TextButton(
                        onClick = {
                            passwordVisible = !passwordVisible
                        }
                    ) {
                        Text(
                            text = if (passwordVisible) "Sembunyi" else "Lihat",
                            color = ForestGreen,
                            fontSize = 12.sp
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen,
                    cursorColor = ForestGreen
                )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Pesan Error
        loginViewModel.errorMessage?.let { pesan ->
            Text(
                text = pesan,
                color = MaterialTheme.colorScheme.error,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        // Tombol Login atau Registrasi
        Button(
            onClick = {
                if (showRegister) {
                    loginViewModel.register(
                        username,
                        email,
                        password,
                        confirmPassword
                    )
                } else {
                    loginViewModel.login(email, password)
                }
            },
            enabled = !loginViewModel.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ForestGreen
            )
        ) {
            if (loginViewModel.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(23.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = if (showRegister) "DAFTAR" else "MASUK",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Pindah Login dan Registrasi
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (showRegister)
                    "Sudah punya akun? "
                else
                    "Belum punya akun? ",
                fontSize = 13.sp,
                color = GrayText
            )

            TextButton(
                onClick = {
                    showRegister = !showRegister

                    email = ""
                    password = ""
                    username = ""
                    confirmPassword = ""

                    successMessage = null
                    loginViewModel.resetState()
                    loginViewModel.resetRegisterState()
                }
            ) {
                Text(
                    text = if (showRegister)
                        "Masuk"
                    else
                        "Daftar sekarang",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreen
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "TernakKU",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = ForestGreen
        )

        Text(
            text = "Solusi Pengelolaan Peternakan",
            fontSize = 11.sp,
            color = GrayText,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(25.dp))
    }
}
