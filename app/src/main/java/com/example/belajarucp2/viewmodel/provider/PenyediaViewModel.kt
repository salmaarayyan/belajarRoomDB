package com.example.belajarucp2.viewmodel.provider
//buat package viewmodel untuk wadah semua viewmodel
//factory yang menyediakan cara untuk membuat semua viewmodel dengan repository yang dibutuhkan
//factory = cara custom bikin viewmodel dgn parameter
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.belajarucp2.repositori.AplikasiPenonton
import com.example.belajarucp2.viewmodel.DetailViewModel
import com.example.belajarucp2.viewmodel.EditViewModel
import com.example.belajarucp2.viewmodel.EntryViewModel
import com.example.belajarucp2.viewmodel.HomeViewModel

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(aplikasiPenonton().container.repositoryPenonton)
        }
        initializer {
            EntryViewModel(aplikasiPenonton().container.repositoryPenonton)
        }
        initializer {
            DetailViewModel(
                this.createSavedStateHandle(),
                aplikasiPenonton().container.repositoryPenonton
            )
        }
        initializer {
            EditViewModel(
                this.createSavedStateHandle(),
                aplikasiPenonton().container.repositoryPenonton
            )
        }
    }
}

fun CreationExtras.aplikasiPenonton(): AplikasiPenonton =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiPenonton)
