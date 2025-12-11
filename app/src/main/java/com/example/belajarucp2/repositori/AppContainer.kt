package com.example.belajarucp2.repositori
//appcontainer adalah wadah yang nyediain repositori untuk viewmodel
//definisikan application class difile ini
//ini adalah class yang jalan pertama kali saat aplikasi dibuka
//deklarasikan di androidmanifest agar tidak crash ketika di run
import android.content.Context
import android.app.Application
import com.example.belajarucp2.room.DatabasePenonton

// Interface untuk Container
interface AppContainer {
    val repositoryPenonton: RepositoryPenonton
}

// Implementasi Container
class ContainerDataApp(private val context: Context) : AppContainer {
    override val repositoryPenonton: RepositoryPenonton by lazy {
        OfflineRepositoryPenonton(DatabasePenonton.getDatabase(context).penontonDao())
    }
}



class AplikasiPenonton : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(this)
    }
}