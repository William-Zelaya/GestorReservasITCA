/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aniba
 */


public class Aula {
    private String nombre;
    private TipoAula tipo;
    private int capacidad;

    public Aula(String nombre, TipoAula tipo, int capacidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public TipoAula getTipo() {
        return tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(TipoAula tipo) {
        this.tipo = tipo;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return String.format("Aula: %s | Tipo: %s | Capacidad: %d",
                nombre, tipo, capacidad);
    }
}