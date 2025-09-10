/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author sergi
 */
public class Renta {
    private Vehiculo vehiculo;
    private String nombreCliente;
    private String telefonoCliente;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double tarifaDiaria;
    private boolean activa;
    
    public Renta(Vehiculo vehiculo, String nombreCliente, String telefonoCliente, 
                 LocalDate fechaInicio, LocalDate fechaFin, double tarifaDiaria) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío");
        }
        if (telefonoCliente == null || telefonoCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono del cliente no puede estar vacío");
        }
        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("Fechas de renta inválidas");
        }
        if (tarifaDiaria <= 0) {
            throw new IllegalArgumentException("La tarifa diaria debe ser mayor a cero");
        }
        this.vehiculo = vehiculo;
        this.nombreCliente = nombreCliente;
        this.telefonoCliente = telefonoCliente;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tarifaDiaria = tarifaDiaria;
        this.activa = true;
    }
    
    public double calcularCostoTotal() {
        long diasRenta = ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        if (diasRenta <= 0) {
            diasRenta = 1; // Mínimo un día
        }
        return diasRenta * tarifaDiaria;
    }
    
    public long calcularDiasRenta() {
        return ChronoUnit.DAYS.between(fechaInicio, fechaFin);
    }
    
    public void finalizarRenta() {
        this.activa = false;
        this.fechaFin = LocalDate.now();
    }
    
    public void extenderRenta(LocalDate nuevaFechaFin) {
        if (nuevaFechaFin.isAfter(this.fechaFin)) {
            this.fechaFin = nuevaFechaFin;
        }
    }
    
    public void mostrarInfoRenta() {
        System.out.println("=== INFORMACIÓN DE RENTA ===");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Teléfono: " + telefonoCliente);
        System.out.println("Vehículo rentado: " + vehiculo.getMarca() + " " + vehiculo.getModelo());
        System.out.println("Fecha inicio: " + fechaInicio);
        System.out.println("Fecha fin: " + fechaFin);
        System.out.println("Días de renta: " + calcularDiasRenta());
        System.out.println("Tarifa diaria: $" + tarifaDiaria);
        System.out.println("Costo total: $" + calcularCostoTotal());
        System.out.println("Estado: " + (activa ? "Activa" : "Finalizada"));
        System.out.println("=============================");
    }
    
    // Getters y Setters
    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(double tarifaDiaria) {
        this.tarifaDiaria = tarifaDiaria;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}
