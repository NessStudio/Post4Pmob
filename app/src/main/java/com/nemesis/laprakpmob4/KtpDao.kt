package com.nemesis.laprakpmob4

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface KtpDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(dataKtp: DataKtp)

    @Query("DELETE FROM dataktp")
    fun deleteAll()

    @Query("SELECT * from dataktp ORDER BY nik ASC")
    fun getAllKtp(): LiveData<List<DataKtp>>
}
