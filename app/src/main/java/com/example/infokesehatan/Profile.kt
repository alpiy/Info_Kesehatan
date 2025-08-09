package com.example.infokesehatan

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.infokesehatan.ui.theme.InfoKesehatanTheme
import androidx.compose.material3.MaterialTheme

// Tampilan isi halaman Profile
@Composable
fun Profile(modifier: Modifier = Modifier, navController: NavController) {
    val msg = navController.currentBackStackEntry?.savedStateHandle?.get<String>("msg")
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // ... (Isi lengkap dari modul, termasuk Image, Text, dan Button) ...
        Image(
            painter = painterResource(R.drawable.profile),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
        )
        Text(
            text = stringResource(R.string.profile),
            modifier = Modifier.paddingFromBaseline(top = 24.dp, bottom = 8.dp),
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "Seorang Pengembara yang sedang mencari Kebenaran di Kota Malang yang Dingin",
            modifier = Modifier.padding(30.dp),
            overflow = TextOverflow.Clip,
            maxLines = 5,
            color = Color.White,
            fontSize = 20.sp,
            fontFamily = FontFamily.Monospace,
            letterSpacing = 4.sp,
            textAlign = TextAlign.Center,
        )
        Button(
            onClick = { navController.navigate("homescreen") }
        ) {
            Text("Go to Home Screen")
        }
        Spacer(modifier = Modifier.height(8.dp))
        msg?.let { Text(it) }
    }
}

// Pembungkus layar Profile dengan Scaffold
@Composable
fun ProfileScreen(navController: NavController) {
    InfoKesehatanTheme  { // Ganti dengan nama tema Anda
        Scaffold(
            bottomBar = {
                BottomNavigation(navController)
            }
        ) { padding ->
            Profile(Modifier.padding(padding), navController)
        }
    }
}