package com.example.belajarucp2.room
//DAO (data access object) tempat semua operasi CRUD
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PenontonDao {
    @Insert
    suspend fun insertPenonton(penonton: Penonton)

    @Update
    suspend fun updatePenonton(penonton: Penonton)

    @Delete
    suspend fun deletePenonton(penonton: Penonton)

    @Query("SELECT * from tblPenonton WHERE id = :id")
    fun getPenonton(id: Int): Flow<Penonton?>

    @Query("SELECT * from tblPenonton ORDER BY nama ASC")
    fun getAllPenonton(): Flow<List<Penonton>>
}
