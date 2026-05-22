package com.mejia.nodocivico.data.local.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.mejia.nodocivico.data.local.ReporteEntity

@Dao
interface ReporteDao {

    @Insert
    suspend fun insertarReporte(reporte: ReporteEntity)

    @Update
    suspend fun actualizarReporte(reporte: ReporteEntity)

    @Delete
    suspend fun eliminarReporte(reporte: ReporteEntity)

    @Query("SELECT * FROM reportes")
    suspend fun obtenerReportes(): List<ReporteEntity>

    @Query("SELECT * FROM reportes WHERE id = :id")
    suspend fun obtenerReportePorId(id: Int): ReporteEntity?
}