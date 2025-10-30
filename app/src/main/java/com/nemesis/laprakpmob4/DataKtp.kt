package com.nemesis.laprakpmob4

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DataKtp(
    @PrimaryKey
    @ColumnInfo(name = "nik")
    var nik: Long = 0L,

    @ColumnInfo(name = "nama")
    var nama: String? = null,

    @ColumnInfo(name = "kabupaten")
    var kabupaten: String? = null,

    @ColumnInfo(name = "kecamatan")
    var kecamatan: String? = null,

    @ColumnInfo(name = "desa")
    var desa: String? = null,

    @ColumnInfo(name = "rt")
    var rt: Int? = null,

    @ColumnInfo(name = "rw")
    var rw: Int? = null,

    @ColumnInfo(name = "gender")
    var gender: String? = null,

    @ColumnInfo(name = "status")
    var status: String? = null
)
