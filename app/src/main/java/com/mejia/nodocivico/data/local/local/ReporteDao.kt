package com.mejia.nodocivico.data.local.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.OnConflictStrategy
import com.mejia.nodocivico.data.local.ReporteEntity

@Dao
interface ReporteDao {

    @Insert
    suspend fun insertarReporte(reporte: ReporteEntity)

    @Query("DELETE FROM reportes WHERE estado = 'Sincronizado'")
    suspend fun eliminarReportesApi()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(reportes: List<ReporteEntity>)


    @Update
    suspend fun actualizarReporte(reporte: ReporteEntity)

    @Delete
    suspend fun eliminarReporte(reporte: ReporteEntity)

    @Query("SELECT * FROM reportes")
    suspend fun obtenerReportes(): List<ReporteEntity>

    @Query("SELECT * FROM reportes WHERE id = :id")
    suspend fun obtenerReportePorId(id: Int): ReporteEntity?


}