package com.example.belajarucp2.repositori
//buat package repositori untuk mengatur alur data
//repositori adalah perantara antara DAO dan viewmodel
//tujuannya agar viewmodel tidak perlu tahu dari mana data berasal (bisa dari database lokal, bisa dari internet)
import com.example.belajarucp2.room.Penonton
import com.example.belajarucp2.room.PenontonDao
import kotlinx.coroutines.flow.Flow

// Interface untuk fleksibilitas (best practice)
interface RepositoryPenonton { //
    fun getAllPenontonStream(): Flow<List<Penonton>>

    fun getPenontonStream(id: Int): Flow<Penonton?>

    suspend fun insertPenonton(penonton: Penonton)

    suspend fun deletePenonton(penonton: Penonton)

    suspend fun updatePenonton(penonton: Penonton)
}

// Implementasi Repository

class OfflineRepositoryPenonton(private val penontonDao: PenontonDao) : RepositoryPenonton {
    override fun getAllPenontonStream(): Flow<List<Penonton>> = penontonDao.getAllPenonton()

    override fun getPenontonStream(id: Int): Flow<Penonton?> = penontonDao.getPenonton(id)

    override suspend fun insertPenonton(penonton: Penonton) = penontonDao.insertPenonton(penonton)

    override suspend fun deletePenonton(penonton: Penonton) = penontonDao.deletePenonton(penonton)

    override suspend fun updatePenonton(penonton: Penonton) = penontonDao.updatePenonton(penonton)
}
