/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaEvento extends Reserva {
    private TipoEvento tipoEvento;

    public ReservaEvento(TipoEvento tipoEvento, String id, Aula aula, String responsable,
                          LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        super(id, aula, responsable, fecha, horaInicio, horaFin);
        this.tipoEvento = tipoEvento;
    }

    @Override
    public boolean validar() {
        return aula.getTipo() == TipoAula.AUDITORIO; // Solo se permite en auditorios
    }

    @Override
    public String toString() {
        return super.toString() + " | Evento: " + tipoEvento;
    }
}
