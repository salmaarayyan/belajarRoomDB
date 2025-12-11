package com.example.belajarucp2.viewmodel
//mengatur logika halaman edit data
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.belajarucp2.repositori.RepositoryPenonton
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryPenonton: RepositoryPenonton
) : ViewModel() {

    var uiStatePenonton by mutableStateOf(UIStatePenonton())
        private set

    private val idPenonton: Int = checkNotNull(savedStateHandle[DetailViewModel.ITEM_ID_ARG])

    init {
        viewModelScope.launch {
            uiStatePenonton = repositoryPenonton.getPenontonStream(idPenonton)
                .filterNotNull()
                .first()
                .toUiStatePenonton(true)
        }
    }

    fun updateUiState(detailPenonton: DetailPenonton) {
        uiStatePenonton = UIStatePenonton(
            detailPenonton = detailPenonton,
            isEntryValid = validasiInput(detailPenonton)
        )
    }

    private fun validasiInput(uiState: DetailPenonton = uiStatePenonton.detailPenonton): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenisKelamin.isNotBlank() &&
                    section.isNotBlank() && posisi.isNotBlank()
        }
    }

    suspend fun updatePenonton() {
        if (validasiInput(uiStatePenonton.detailPenonton)) {
            repositoryPenonton.updatePenonton(uiStatePenonton.detailPenonton.toPenonton())
        }
    }
}
