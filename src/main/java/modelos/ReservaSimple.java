/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaSimple extends Reserva {

    public ReservaSimple(String id, Aula aula, String responsable, LocalDate fecha,
                         LocalTime horaInicio, LocalTime horaFin) {
        super(id, aula, responsable, fecha, horaInicio, horaFin);
    }

    @Override
    public boolean validar() {
        // Aquí podrías añadir reglas, por ahora devolvemos true
        return horaFin.isAfter(horaInicio);
    }
}
