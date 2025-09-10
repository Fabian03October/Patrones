package vehiculos;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String telefono;
    private String cedula;
    private List<Renta> historialRentas;
    private List<Reservacion> reservaciones;

    public Cliente(String nombre, String telefono, String cedula) {
        // Validaciones
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }
        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException("La cédula no puede estar vacía");
        }
        
        this.nombre = nombre;
        this.telefono = telefono;
        this.cedula = cedula;
        this.historialRentas = new ArrayList<>();
        this.reservaciones = new ArrayList<>();
    }

    public void agregarRenta(Renta renta) {
        historialRentas.add(renta);
    }

    public void agregarReservacion(Reservacion reservacion) {
        reservaciones.add(reservacion);
    }

    public List<Renta> getHistorialRentas() {
        return historialRentas;
    }

    public List<Reservacion> getReservaciones() {
        return reservaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCedula() {
        return cedula;
    }
}
