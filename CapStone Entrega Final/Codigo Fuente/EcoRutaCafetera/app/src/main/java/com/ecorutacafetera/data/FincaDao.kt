package com.ecorutacafetera.data

import androidx.room.*
import com.ecorutacafetera.model.Finca
import com.ecorutacafetera.model.Usuario
import kotlinx.coroutines.flow.Flow

@Dao
interface FincaDao {

    // Fincas
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarFinca(finca: Finca)

    @Update
    suspend fun actualizarFinca(finca: Finca)

    @Delete
    suspend fun eliminarFinca(finca: Finca)

    @Query("SELECT * FROM fincas")
    fun obtenerFincas(): Flow<List<Finca>>

    @Query("SELECT * FROM fincas WHERE sincronizado = 0")
    suspend fun obtenerFincasNoSincronizadas(): List<Finca>

    @Query("UPDATE fincas SET sincronizado = 1 WHERE id = :id")
    suspend fun marcarComoSincronizada(id: Int)

    @Query("DELETE FROM fincas WHERE registradoPor = :nombreUsuario")
    suspend fun eliminarFincasPorUsuario(nombreUsuario: String)

    // Usuarios
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarUsuario(usuario: Usuario)

    @Update
    suspend fun actualizarUsuario(usuario: Usuario)

    @Delete
    suspend fun eliminarUsuario(usuario: Usuario)

    @Query("SELECT * FROM usuarios WHERE nombreUsuario = :nombreUsuario AND contrasena = :contrasena")
    suspend fun obtenerUsuario(nombreUsuario: String, contrasena: String): Usuario?

    @Query("SELECT * FROM usuarios WHERE nombreUsuario = :nombreUsuario")
    suspend fun buscarUsuario(nombreUsuario: String): Usuario?
}