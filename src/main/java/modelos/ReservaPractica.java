/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaPractica extends Reserva {

    private String laboratorio;

    public ReservaPractica(String laboratorio, String id, Aula aula, String responsable,
                           LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        super(id, aula, responsable, fecha, horaInicio, horaFin);
        this.laboratorio = laboratorio;
    }

    @Override
    public boolean validar() {
        // Solo se permiten prácticas en laboratorios
        return aula.getTipo() == TipoAula.LABORATORIO;
    }

    @Override
    public String toString() {
        return super.toString() + " | Práctica: " + laboratorio;
    }
}
