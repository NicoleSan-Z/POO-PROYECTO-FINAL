/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.pkgfinal.poo;

/**
 *
 * @author Nicole
 */
public class SistemaHotel {
    private Empleados[] empleados;
    private int contadorEmpleados;
    private Habitaciones[] habitaciones;
    private int contadorHabitaciones;
    private ServiciosAdicionales[] servicios;
    private int contadorServicios;
    private Huespedes[] huespedes;
    private int contadorHuespedes;
    private Reservas[] reservas;
    private int contadorReservas;
    private Estadia[] estadias;
    private int contadorEstadias;
    private ConsumoServiciosAdicionales[] consumos;
    private int contadorConsumos;
    private Empleados empleadoActual;
    
    public SistemaHotel() {
        this.empleados = new Empleados[100];
        this.contadorEmpleados = 0;
        this.habitaciones = new Habitaciones[100];
        this.contadorHabitaciones = 0;
        this.servicios = new ServiciosAdicionales[100];
        this.contadorServicios = 0;
        this.huespedes = new Huespedes[100];
        this.contadorHuespedes = 0;
        this.reservas = new Reservas[200];
        this.contadorReservas = 0;
        this.estadias = new Estadia[200];
        this.contadorEstadias = 0;
        this.consumos = new ConsumoServiciosAdicionales[500];
        this.contadorConsumos = 0;
        
        //Administrador para prueba
        Administrador admin = new Administrador("00000000", "Admin", "Sistema", "Administrador", "admin", "admin123");
        agregarEmpleado(admin);
        
        //Recepcionista para prueba
        Recepcionista recep = new Recepcionista("00000001", "Recep1", "Prueba", "Recepcionista", "recep", "recepcionista123");
        agregarEmpleado(recep);
        
        //Servicios adicionales para prueba
        ServiciosAdicionales servicio1 = new ServiciosAdicionales("Lavandería", 15.00);
        agregarServicio(servicio1);
        ServiciosAdicionales servicio2 = new ServiciosAdicionales("Servicio a la habitación", 25.00);
        agregarServicio(servicio2);
        ServiciosAdicionales servicio3 = new ServiciosAdicionales("Frigobar", 10.00);
        agregarServicio(servicio3);
        ServiciosAdicionales servicio4 = new ServiciosAdicionales("Servicio de turismo", 50.00);
        agregarServicio(servicio4);
    }
    
    //Autenticación
    public boolean autenticar(String usuario, String contrasena) {
        for (int i = 0; i < contadorEmpleados; i++) {
            if (empleados[i].getUsuario().equals(usuario) && 
                empleados[i].getContrasena().equals(contrasena)) {
                empleadoActual = empleados[i];
                return true;
            }
        }
        return false;
    }
    
    public Empleados getEmpleadoActual() {
        return empleadoActual;
    }
    
    public void cerrarSesion() {
        empleadoActual = null;
    }
    
    public void agregarEmpleado(Empleados empleado) {
        if (contadorEmpleados < empleados.length) {
            empleados[contadorEmpleados] = empleado;
            contadorEmpleados++;
        }
    }
    
    public Empleados buscarEmpleado(String dni) {
        for (int i = 0; i < contadorEmpleados; i++) {
            if (empleados[i].getDni().equals(dni)) {
                return empleados[i];
            }
        }
        return null;
    }
    
    public boolean modificarEmpleado(String dni, String nombres, String apellidos, String rol, String usuario, String contrasena) {
        Empleados emp = buscarEmpleado(dni);
        if (emp != null) {
            emp.setNombres(nombres);
            emp.setApellidos(apellidos);
            emp.setRol(rol);
            emp.setUsuario(usuario);
            emp.setContrasena(contrasena);
            return true;
        }
        return false;
    }
    
    public boolean eliminarEmpleado(String dni) {
        for (int i = 0; i < contadorEmpleados; i++) {
            if (empleados[i].getDni().equals(dni)) {
                for (int j = i; j < contadorEmpleados - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }
                empleados[contadorEmpleados - 1] = null;
                contadorEmpleados--;
                return true;
            }
        }
        return false;
    }
    
    public Empleados[] getEmpleados() {
        Empleados[] resultado = new Empleados[contadorEmpleados];
        for (int i = 0; i < contadorEmpleados; i++) {
            resultado[i] = empleados[i];
        }
        return resultado;
    }
    
    public void agregarHabitacion(Habitaciones habitacion) {
        if (contadorHabitaciones < habitaciones.length) {
            habitaciones[contadorHabitaciones] = habitacion;
            contadorHabitaciones++;
        }
    }
    
    public Habitaciones buscarHabitacion(int numero) {
        for (int i = 0; i < contadorHabitaciones; i++) {
            if (habitaciones[i].getNumero() == numero) {
                return habitaciones[i];
            }
        }
        return null;
    }
    
    public boolean modificarHabitacion(int numero, int capacidad, double precio, TipoHabitacion tipo) {
        Habitaciones hab = buscarHabitacion(numero);
        if (hab != null) {
            hab.setCapacidadMaxima(capacidad);
            hab.setPrecioxnoche(precio);
            hab.setTipo(tipo);
            return true;
        }
        return false;
    }
    
    public boolean eliminarHabitacion(int numero) {
        for (int i = 0; i < contadorHabitaciones; i++) {
            if (habitaciones[i].getNumero() == numero) {
                for (int j = i; j < contadorHabitaciones - 1; j++) {
                    habitaciones[j] = habitaciones[j + 1];
                }
                habitaciones[contadorHabitaciones - 1] = null;
                contadorHabitaciones--;
                return true;
            }
        }
        return false;
    }
    
    public Habitaciones[] getHabitaciones() {
        Habitaciones[] resultado = new Habitaciones[contadorHabitaciones];
        for (int i = 0; i < contadorHabitaciones; i++) {
            resultado[i] = habitaciones[i];
        }
        return resultado;
    }
    
    public void agregarServicio(ServiciosAdicionales servicio) {
        if (contadorServicios < servicios.length) {
            servicios[contadorServicios] = servicio;
            contadorServicios++;
        }
    }
    
    public ServiciosAdicionales buscarServicio(String nombre) {
        for (int i = 0; i < contadorServicios; i++) {
            if (servicios[i].getNombre().equals(nombre)) {
                return servicios[i];
            }
        }
        return null;
    }
    
    public boolean modificarServicio(String nombre, double precio) {
        ServiciosAdicionales serv = buscarServicio(nombre);
        if (serv != null) {
            serv.setPrecio(precio);
            return true;
        }
        return false;
    }
    
    public boolean eliminarServicio(String nombre) {
        for (int i = 0; i < contadorServicios; i++) {
            if (servicios[i].getNombre().equals(nombre)) {
                for (int j = i; j < contadorServicios - 1; j++) {
                    servicios[j] = servicios[j + 1];
                }
                servicios[contadorServicios - 1] = null;
                contadorServicios--;
                return true;
            }
        }
        return false;
    }
    
    public ServiciosAdicionales[] getServicios() {
        ServiciosAdicionales[] resultado = new ServiciosAdicionales[contadorServicios];
        for (int i = 0; i < contadorServicios; i++) {
            resultado[i] = servicios[i];
        }
        return resultado;
    }
    
    public void agregarHuesped(Huespedes huesped) {
        if (contadorHuespedes < huespedes.length) {
            huespedes[contadorHuespedes] = huesped;
            contadorHuespedes++;
        }
    }
    
    public Huespedes buscarHuesped(String dni) {
        for (int i = 0; i < contadorHuespedes; i++) {
            if (huespedes[i].getDni().equals(dni)) {
                return huespedes[i];
            }
        }
        return null;
    }
    
    public boolean modificarHuesped(String dni, String nombres, String apellidos, String email, String celular) {
        Huespedes hues = buscarHuesped(dni);
        if (hues != null) {
            hues.setNombres(nombres);
            hues.setApellidos(apellidos);
            hues.setEmail(email);
            hues.setCelular(celular);
            return true;
        }
        return false;
    }
    
    public boolean eliminarHuesped(String dni) {
        for (int i = 0; i < contadorHuespedes; i++) {
            if (huespedes[i].getDni().equals(dni)) {
                for (int j = i; j < contadorHuespedes - 1; j++) {
                    huespedes[j] = huespedes[j + 1];
                }
                huespedes[contadorHuespedes - 1] = null;
                contadorHuespedes--;
                return true;
            }
        }
        return false;
    }
    
    public Huespedes[] getHuespedes() {
        Huespedes[] resultado = new Huespedes[contadorHuespedes];
        for (int i = 0; i < contadorHuespedes; i++) {
            resultado[i] = huespedes[i];
        }
        return resultado;
    }
    
    public void agregarReserva(Reservas reserva) {
        if (contadorReservas < reservas.length) {
            reservas[contadorReservas] = reserva;
            contadorReservas++;
        }
    }
    
    public Reservas[] getReservas() {
        Reservas[] resultado = new Reservas[contadorReservas];
        for (int i = 0; i < contadorReservas; i++) {
            resultado[i] = reservas[i];
        }
        return resultado;
    }
    
    public boolean verificarDisponibilidad(TipoHabitacion tipo, String fechaInicio, String fechaFin) {
        //Ver si hay habitaciones del tipo
        for (int i = 0; i < contadorHabitaciones; i++) {
            if (habitaciones[i].getTipo() == tipo && habitaciones[i].getEstado() == EstadoHabitaciones.Limpia) {
                //Ver que no este ocupada en esas fechas
                boolean disponible = true;
                for (int j = 0; j < contadorEstadias; j++) {
                    if (estadias[j].isActiva() && estadias[j].getHabitacion().getNumero() == habitaciones[i].getNumero()) {
                        disponible = false;
                        break;
                    }
                }
                if (disponible) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean hacerCheckIn(Reservas reserva, int numeroHabitacion, String fechaCheckIn) {
        Habitaciones hab = buscarHabitacion(numeroHabitacion);
        if (hab != null && hab.getEstado() == EstadoHabitaciones.Limpia && hab.getTipo() == reserva.getTipo()) {
            Estadia estadia = new Estadia(reserva, hab, fechaCheckIn);
            if (contadorEstadias < estadias.length) {
                estadias[contadorEstadias] = estadia;
                contadorEstadias++;
                hab.setEstado(EstadoHabitaciones.Ocupada);
                reserva.setActiva(false);
                return true;
            }
        }
        return false;
    }
    
    public Estadia buscarEstadiaActiva(String dniHuesped) {
        for (int i = 0; i < contadorEstadias; i++) {
            if (estadias[i].isActiva() && estadias[i].getReserva().getHuesped().getDni().equals(dniHuesped)) {
                return estadias[i];
            }
        }
        return null;
    }
    
    public double hacerCheckOut(String dniHuesped, String fechaCheckOut) {
        Estadia estadia = buscarEstadiaActiva(dniHuesped);
        if (estadia != null) {
            estadia.setFechaCheckOut(fechaCheckOut);
            estadia.setActiva(false);
            //Precio de la estdía
            int noches = estadia.calcularNoches();
            double totalHabitacion = estadia.getHabitacion().getPrecioxnoche() * noches;
            double totalServicios = 0.0;
            //Sumar consumos adicionales
            for (int i = 0; i < contadorConsumos; i++) {
                if (consumos[i].getHuesped().getDni().equals(dniHuesped)) {
                    totalServicios += consumos[i].getServicio().getPrecio() * consumos[i].getCantidad();
                }
            }
            
            double total = totalHabitacion + totalServicios;
            estadia.setTotalFacturado(total);
            
            estadia.getHabitacion().setEstado(EstadoHabitaciones.Sucia);
            
            return total;
        }
        return 0.0;
    }
    
    public Estadia[] getEstadias() {
        Estadia[] resultado = new Estadia[contadorEstadias];
        for (int i = 0; i < contadorEstadias; i++) {
            resultado[i] = estadias[i];
        }
        return resultado;
    }
    
    public void registrarConsumo(String dniHuesped, ServiciosAdicionales servicio, int cantidad) {
        Huespedes huesped = buscarHuesped(dniHuesped);
        if (huesped != null && buscarEstadiaActiva(dniHuesped) != null) {
            if (contadorConsumos < consumos.length) {
                consumos[contadorConsumos] = new ConsumoServiciosAdicionales(huesped, servicio, cantidad);
                contadorConsumos++;
            }
        }
    }
    
    public ConsumoServiciosAdicionales[] getConsumosPorHuesped(String dniHuesped) {
        int count = 0;
        for (int i = 0; i < contadorConsumos; i++) {
            if (consumos[i].getHuesped().getDni().equals(dniHuesped)) {
                count++;
            }
        }
        ConsumoServiciosAdicionales[] resultado = new ConsumoServiciosAdicionales[count];
        int index = 0;
        for (int i = 0; i < contadorConsumos; i++) {
            if (consumos[i].getHuesped().getDni().equals(dniHuesped)) {
                resultado[index++] = consumos[i];
            }
        }
        return resultado;
    }
    
    public String generarReporteOcupacion() {
        StringBuilder reporte = new StringBuilder("=== REPORTE DE OCUPACIÓN ===\n\n");
        for (int i = 0; i < contadorHabitaciones; i++) {
            Habitaciones hab = habitaciones[i];
            reporte.append("Habitación ").append(hab.getNumero()).append(" - Tipo: ").append(hab.getTipo()).append(" - Estado: ").append(hab.getEstado());
            //Ver si está ocupada
            for (int j = 0; j < contadorEstadias; j++) {
                if (estadias[j].isActiva() && estadias[j].getHabitacion().getNumero() == hab.getNumero()) {
                    reporte.append(" - Ocupada por: ").append(estadias[j].getReserva().getHuesped().getNombres()).append(" ").append(estadias[j].getReserva().getHuesped().getApellidos());
                    break;
                }
            }
            reporte.append("\n");
        }
        return reporte.toString();
    }
    
    public String generarReporteIngresos(String fechaInicio, String fechaFin) {
        double totalHabitaciones = 0.0;
        double totalServicios = 0.0;
        
        for (int i = 0; i < contadorEstadias; i++) {
            Estadia est = estadias[i];
            if (!est.isActiva() && est.getFechaCheckOut() != null) {
                //Ver si está en el rango de fechas
                if (est.getFechaCheckOut().compareTo(fechaInicio) >= 0 && est.getFechaCheckOut().compareTo(fechaFin) <= 0) {
                    //Calcular costo de habitación
                    int noches = est.calcularNoches();
                    double costoHabitacion = est.getHabitacion().getPrecioxnoche() * noches;
                    totalHabitaciones += costoHabitacion;
                    //Sumar servicios de esta estadía
                    ConsumoServiciosAdicionales[] consumosEst = getConsumosPorHuesped(est.getReserva().getHuesped().getDni());
                    for (ConsumoServiciosAdicionales consumo : consumosEst) {
                        totalServicios += consumo.getServicio().getPrecio() * consumo.getCantidad();
                    }
                }
            }
        }
        
        StringBuilder reporte = new StringBuilder("=== REPORTE DE INGRESOS ===\n");
        reporte.append("Período: ").append(fechaInicio).append(" a ").append(fechaFin).append("\n\n");
        reporte.append("Ingresos por Habitaciones: $").append(String.format("%.2f", totalHabitaciones)).append("\n");
        reporte.append("Ingresos por Servicios: $").append(String.format("%.2f", totalServicios)).append("\n");
        reporte.append("TOTAL: $").append(String.format("%.2f", totalHabitaciones + totalServicios)).append("\n");
        
        return reporte.toString();
    }
}
