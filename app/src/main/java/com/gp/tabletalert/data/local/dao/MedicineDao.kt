package com.gp.tabletalert.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.gp.tabletalert.data.local.entity.MedicineEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicineDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(medicine: MedicineEntity): Long

    @Update
    suspend fun update(medicine: MedicineEntity)

    @Delete
    suspend fun delete(medicine: MedicineEntity)

    @Query("SELECT * FROM medicines WHERE isActive = 1 ORDER BY name ASC")
    fun getAllActive(): Flow<List<MedicineEntity>>

    @Query("SELECT * FROM medicines WHERE id = :id")
    suspend fun getById(id: Long): MedicineEntity?

    @Query("UPDATE medicines SET stockCount = stockCount - 1 WHERE id = :id AND stockCount > 0")
    suspend fun decrementStock(id: Long)

    @Query("SELECT * FROM medicines WHERE stockCount <= 5 AND isActive = 1")
    fun getLowStock(): Flow<List<MedicineEntity>>

    @Query("UPDATE medicines SET isActive = 0 WHERE id = :id")
    suspend fun deactivate(id: Long)
}
