package com.example.belajarucp2.viewmodel
//mengatur logika halaman tambah data baru
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.belajarucp2.repositori.RepositoryPenonton
import com.example.belajarucp2.room.Penonton


class EntryViewModel(private val repositoryPenonton: RepositoryPenonton) : ViewModel() {

    var uiStatePenonton by mutableStateOf(UIStatePenonton())
        private set

    // Validasi input: semua field harus diisi
    private fun validasiInput(uiState: DetailPenonton = uiStatePenonton.detailPenonton): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenisKelamin.isNotBlank() &&
                    section.isNotBlank() && posisi.isNotBlank()
        }
    }

    // Update UI State saat user mengetik
    fun updateUiState(detailPenonton: DetailPenonton) {
        uiStatePenonton = UIStatePenonton(
            detailPenonton = detailPenonton,
            isEntryValid = validasiInput(detailPenonton)
        )
    }

    // Simpan data penonton ke database
    suspend fun savePenonton() {
        if (validasiInput()) {
            repositoryPenonton.insertPenonton(uiStatePenonton.detailPenonton.toPenonton())
        }
    }
}

/**
 * Mewakili status UI saat ini untuk form entry
 */
data class UIStatePenonton(
    val detailPenonton: DetailPenonton = DetailPenonton(),
    val isEntryValid: Boolean = false
)

/**
 * Data class untuk form input
 */
data class DetailPenonton(
    val id: Int = 0,
    val nama: String = "",
    val jenisKelamin: String = "",
    val section: String = "",
    val posisi: String = ""
)

/**
 * Fungsi untuk convert DetailPenonton ke Penonton (entity)
 */
fun DetailPenonton.toPenonton(): Penonton = Penonton(
    id = id,
    nama = nama,
    jenisKelamin = jenisKelamin,
    section = section,
    posisi = posisi
)

/**
 * Fungsi untuk convert Penonton (entity) ke UIStatePenonton
 */
fun Penonton.toUiStatePenonton(isEntryValid: Boolean = false): UIStatePenonton = UIStatePenonton(
    detailPenonton = this.toDetailPenonton(),
    isEntryValid = isEntryValid
)

/**
 * Fungsi untuk convert Penonton (entity) ke DetailPenonton
 */
fun Penonton.toDetailPenonton(): DetailPenonton = DetailPenonton(
    id = id,
    nama = nama,
    jenisKelamin = jenisKelamin,
    section = section,
    posisi = posisi
)