/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.pkgfinal.poo;

/**
 *
 * @author Nicole
 */
public class ConsumoServiciosAdicionales {
    private Huespedes huesped;
    private ServiciosAdicionales servicio;
    private int cantidad;

    public ConsumoServiciosAdicionales(Huespedes huesped, ServiciosAdicionales servicio, int cantidad) {
        this.huesped = huesped;
        this.servicio = servicio;
        this.cantidad = cantidad;
    }

    public Huespedes getHuesped() {
        return huesped;
    }

    public ServiciosAdicionales getServicio() {
        return servicio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setHuesped(Huespedes huesped) {
        this.huesped = huesped;
    }

    public void setServicio(ServiciosAdicionales servicio) {
        this.servicio = servicio;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
