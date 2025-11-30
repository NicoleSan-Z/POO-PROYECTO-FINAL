/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.pkgfinal.poo;

/**
 *
 * @author Nicole
 */
public class Habitaciones {
    private int numero;
    private int capacidadMaxima;
    private double precioxnoche;
    private TipoHabitacion tipo;
    private EstadoHabitaciones estado;

    
    public Habitaciones(int numero, int capacidadMaxima, double precioxnoche, TipoHabitacion tipo) {
       this.numero = numero;
       this.capacidadMaxima = capacidadMaxima;
       this.precioxnoche = precioxnoche;
       this.tipo = tipo;
       this.estado = EstadoHabitaciones.Limpia;
    }
    


    public int getNumero() {
        return numero;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public double getPrecioxnoche() {
        return precioxnoche;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public void setPrecioxnoche(double precioxnoche) {
        this.precioxnoche = precioxnoche;
    }

    public void setTipo(TipoHabitacion tipo) {
        this.tipo = tipo;
    }
    
    public EstadoHabitaciones getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoHabitaciones estado) {
        this.estado = estado;
    }
}
