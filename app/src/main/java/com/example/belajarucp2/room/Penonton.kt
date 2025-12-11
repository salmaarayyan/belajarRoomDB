package com.example.belajarucp2.room
//Mendefinisikan struktur tabel database (kolom apa saja yang ada)
//Menggunakan anotasi @Entity dan @Primarykey
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblPenonton") // Nama tabel di database
data class Penonton(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val jenisKelamin: String,
    val section: String,
    val posisi: String
)