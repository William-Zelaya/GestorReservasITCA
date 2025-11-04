/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
    package modelos;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaClase extends Reserva {

    private String materia;

    public ReservaClase(String materia, String id, Aula aula, String responsable,
                        LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        super(id, aula, responsable, fecha, horaInicio, horaFin);
        this.materia = materia;
    }

    @Override
    public boolean validar() {
        // Solo se permiten clases en aulas teóricas
        return aula.getTipo() == TipoAula.TEORIA;
    }

    @Override
    public String toString() {
        return super.toString() + " | Clase de: " + materia;
    }
}
