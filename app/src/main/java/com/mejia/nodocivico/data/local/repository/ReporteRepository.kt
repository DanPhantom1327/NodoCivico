package com.mejia.nodocivico.data.local.repository

import com.mejia.nodocivico.data.local.ReporteEntity
import com.mejia.nodocivico.data.local.local.ReporteDao

class ReporteRepository(
    private val dao: ReporteDao
) {

    suspend fun insertar(reporte: ReporteEntity) {
        dao.insertarReporte(reporte)
    }

    suspend fun actualizar(reporte: ReporteEntity) {
        dao.actualizarReporte(reporte)
    }

    suspend fun eliminar(reporte: ReporteEntity) {
        dao.eliminarReporte(reporte)
    }

    suspend fun obtenerTodos(): List<ReporteEntity> {
        return dao.obtenerReportes()
    }

    suspend fun obtenerPorId(id: Int): ReporteEntity? {
        return dao.obtenerReportePorId(id)
    }
}