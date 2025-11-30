/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.pkgfinal.poo;

import java.time.LocalDate;

/**
 *
 * @author Nicole
 */
public class Reservas {
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private TipoHabitacion tipo;
    private Huespedes huesped;
    private boolean activa;
    
    public Reservas(LocalDate fechaIngreso, LocalDate fechaSalida, TipoHabitacion tipo, Huespedes huesped) {
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.tipo = tipo;
        this.huesped = huesped;
        this.activa = true;
    }
    
    //Constructor para leer String en interfaz
    public Reservas(String fechaIngreso, String fechaSalida, TipoHabitacion tipo, Huespedes huesped) {
        this.fechaIngreso = LocalDate.parse(fechaIngreso);
        this.fechaSalida = LocalDate.parse(fechaSalida);
        this.tipo = tipo;
        this.huesped = huesped;
        this.activa = true;
    }
    
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }
    
    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    
    public LocalDate getFechaSalida() {
        return fechaSalida;
    }
    
    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    
    public TipoHabitacion getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoHabitacion tipo) {
        this.tipo = tipo;
    }
    
    public Huespedes getHuesped() {
        return huesped;
    }
    
    public void setHuesped(Huespedes huesped) {
        this.huesped = huesped;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}

