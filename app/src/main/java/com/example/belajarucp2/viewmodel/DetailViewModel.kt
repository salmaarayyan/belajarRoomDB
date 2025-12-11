package com.example.belajarucp2.viewmodel
//mengatur logika halaman detail untuk 1 data.
//mengambil data berdasarkan ID serta ada fungsi delete
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.belajarucp2.repositori.RepositoryPenonton
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryPenonton: RepositoryPenonton
) : ViewModel() {

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
        const val ITEM_ID_ARG = "idPenonton"
    }

    private val idPenonton: Int = checkNotNull(savedStateHandle[ITEM_ID_ARG])

    val uiDetailState: StateFlow<DetailPenontonUiState> =
        repositoryPenonton.getPenontonStream(idPenonton)
            .filterNotNull()
            .map {
                DetailPenontonUiState(detailPenonton = it.toDetailPenonton())
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = DetailPenontonUiState()
            )

    suspend fun deletePenonton() {
        repositoryPenonton.deletePenonton(uiDetailState.value.detailPenonton.toPenonton())
    }
}

/**
 * UI state untuk Detail Screen
 */
data class DetailPenontonUiState(
    val detailPenonton: DetailPenonton = DetailPenonton()
)
