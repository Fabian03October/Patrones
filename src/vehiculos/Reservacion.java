package vehiculos;

import java.time.LocalDate;

public class Reservacion {
    private Cliente cliente;
    private Vehiculo vehiculo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private boolean activa;

    public Reservacion(Cliente cliente, Vehiculo vehiculo, LocalDate fechaInicio, LocalDate fechaFin) {
        // Validaciones
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("Fechas de reservación inválidas");
        }
        
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.activa = true;
        
        // Agregar la reservación al cliente
        cliente.agregarReservacion(this);
    }

    public boolean seSuperpone(LocalDate inicio, LocalDate fin) {
        return !(fin.isBefore(fechaInicio) || inicio.isAfter(fechaFin));
    }

    public void cancelar() {
        this.activa = false;
    }
    
    public Renta convertirARenta(double tarifaDiaria) {
        if (!activa) {
            throw new IllegalStateException("No se puede convertir una reservación cancelada");
        }
        
        // Crear la renta basada en esta reservación
        Renta renta = new Renta(vehiculo, cliente.getNombre(), cliente.getTelefono(), 
                               fechaInicio, fechaFin, tarifaDiaria);
        
        // Cancelar la reservación ya que se convirtió en renta
        this.cancelar();
        
        // Agregar la renta al historial del cliente
        cliente.agregarRenta(renta);
        
        return renta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public boolean isActiva() {
        return activa;
    }
}
