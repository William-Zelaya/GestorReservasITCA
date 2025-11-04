/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.time.LocalDate;
import java.time.LocalTime;

public abstract class Reserva {
    protected String id;
    protected Aula aula;
    protected String responsable;
    protected LocalDate fecha;
    protected LocalTime horaInicio;
    protected LocalTime horaFin;
    protected boolean activa = true;

    public Reserva(String id, Aula aula, String responsable, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        this.id = id;
        this.aula = aula;
        this.responsable = responsable;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getId() { return id; }
    public Aula getAula() { return aula; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public boolean isActiva() { return activa; }
    public void cancelar() { this.activa = false; }

    public abstract boolean validar();
    
    public String getResponsable() {
        return responsable;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s a %s) Aula: %s",
                id, responsable, fecha, horaInicio, horaFin, aula.getNombre());
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    
}
