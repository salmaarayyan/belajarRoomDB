package com.example.belajarucp2.view.route
//buat package view untuk semua tampilan UI
//ada package route dan uicontroller.
//route untuk tempat definisi route navigasi (alamat setiap halaman)
//uicontroller untuk tempat pengaturan navigasi antar halaman
//destinasiNavigasi = interface yang mendefinisikan struktur destinasi navigasi.
//buat destinasi untuk setiap halaman
interface DestinasiNavigasi {
    /**
     * Nama unik untuk menentukan jalur composable
     */
    val route: String

    /**
     * String resource id untuk judul halaman
     */
    val titleRes: Int
}
