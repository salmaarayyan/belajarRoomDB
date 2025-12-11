package com.example.belajarucp2.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.belajarucp2.R


@Composable
fun SplashScreen(
    onMasukButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Judul Aplikasi
            Text(
                text = stringResource(R.string.judul_splash),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Gambar Ilustrasi (ganti dengan nama file gambar kamu)
            val ilustrasi = painterResource(R.drawable.komunikasi)
            Image(
                painter = ilustrasi,
                contentDescription = "Ilustrasi Penonton",
                modifier = Modifier.size(300.dp)
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Nama Mahasiswa
            Text(
                text = stringResource(R.string.nama_mahasiswa),
                fontSize = 20.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(5.dp))

            // NIM Mahasiswa
            Text(
                text = stringResource(R.string.nim_mahasiswa),
                fontSize = 15.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Button Masuk
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onMasukButtonClicked
            ) {
                Text(stringResource(R.string.btn_masuk))
            }
        }
    }
}