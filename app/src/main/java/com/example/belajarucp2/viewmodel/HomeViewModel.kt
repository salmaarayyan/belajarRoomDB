package com.example.belajarucp2.viewmodel
//untuk mengatur logika halaman home (list data)
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.belajarucp2.repositori.RepositoryPenonton
import com.example.belajarucp2.room.Penonton
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(private val repositoryPenonton: RepositoryPenonton) : ViewModel() {

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }

    val homeUiState: StateFlow<HomeUiState> = repositoryPenonton.getAllPenontonStream()
        .filterNotNull()
        .map { HomeUiState(listPenonton = it.toList()) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = HomeUiState()
        )

    data class HomeUiState(
        val listPenonton: List<Penonton> = listOf()
    )
}