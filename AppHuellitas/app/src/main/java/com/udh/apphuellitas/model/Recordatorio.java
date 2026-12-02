package com.udh.apphuellitas.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "recordatorios")
public class Recordatorio {

    @PrimaryKey
    @NonNull
    private String idRecordatorio = "";

    private String idMascota;
    private String titulo;
    private String tipo;
    private String fecha;
    private String hora;
    private String descripcion;
    private boolean completado;
    private boolean notificacionActiva;

    public Recordatorio() {
    }

    @NonNull
    public String getIdRecordatorio() {
        return idRecordatorio;
    }

    public void setIdRecordatorio(@NonNull String idRecordatorio) {
        this.idRecordatorio = idRecordatorio;
    }

    public String getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(String idMascota) {
        this.idMascota = idMascota;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isCompletado() {
        return completado;
    }

    public void setCompletado(boolean completado) {
        this.completado = completado;
    }


    public boolean isNotificacionActiva() {
        return notificacionActiva;
    }

    public void setNotificacionActiva(boolean notificacionActiva) {
        this.notificacionActiva = notificacionActiva;
    }

}
