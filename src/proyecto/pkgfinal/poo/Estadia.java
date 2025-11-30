/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.pkgfinal.poo;

/**
 *
 * @author Nicole
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Estadia {
    private Reservas reserva;
    private Habitaciones habitacion;
    private String fechaCheckIn;
    private String fechaCheckOut;
    private boolean activa;
    private double totalFacturado;
    
    public Estadia(Reservas reserva, Habitaciones habitacion, String fechaCheckIn) {
        this.reserva = reserva;
        this.habitacion = habitacion;
        this.fechaCheckIn = fechaCheckIn;
        this.activa = true;
        this.totalFacturado = 0.0;
    }
    
    public Reservas getReserva() {
        return reserva;
    }
    
    public void setReserva(Reservas reserva) {
        this.reserva = reserva;
    }
    
    public Habitaciones getHabitacion() {
        return habitacion;
    }
    
    public void setHabitacion(Habitaciones habitacion) {
        this.habitacion = habitacion;
    }
    
    public String getFechaCheckIn() {
        return fechaCheckIn;
    }
    
    public void setFechaCheckIn(String fechaCheckIn) {
        this.fechaCheckIn = fechaCheckIn;
    }
    
    public String getFechaCheckOut() {
        return fechaCheckOut;
    }
    
    public void setFechaCheckOut(String fechaCheckOut) {
        this.fechaCheckOut = fechaCheckOut;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    public double getTotalFacturado() {
        return totalFacturado;
    }
    
    public void setTotalFacturado(double totalFacturado) {
        this.totalFacturado = totalFacturado;
    }
    
    
    public int calcularNoches() {
    if (fechaCheckIn == null || fechaCheckOut == null) {
        return 1;
    }

        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            LocalDate inicio = LocalDate.parse(fechaCheckIn, formato);
            LocalDate fin = LocalDate.parse(fechaCheckOut, formato);
        
            long noches = ChronoUnit.DAYS.between(inicio, fin);

            return (int) Math.max(1, noches);
        }   catch (Exception e) {
            return 1;
    }
    }
}
