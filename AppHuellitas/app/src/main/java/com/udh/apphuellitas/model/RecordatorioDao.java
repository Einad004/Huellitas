package com.udh.apphuellitas.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;

import java.util.List;


@Dao
public interface RecordatorioDao {

    @Insert
    void insertar(Recordatorio recordatorio);

    @Query("SELECT * FROM recordatorios WHERE idMascota = :idMascota ORDER BY fecha ASC, hora ASC")
    List<Recordatorio> listarPorMascota(String idMascota);

    @Query("SELECT * FROM recordatorios WHERE idRecordatorio = :id")
    Recordatorio buscarPorId(String id);

    @Update
    int actualizar(Recordatorio recordatorio);

    @Delete
    int eliminar(Recordatorio recordatorio);
}
