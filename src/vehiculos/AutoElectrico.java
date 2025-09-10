/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author sergi
 */
public class AutoElectrico extends Auto implements Electrico {
    protected double capacidadBateria;
    protected int autonomia;

    public AutoElectrico(String marca, String modelo, int año, double precio, int numPuertas, String tipoCombustible, 
                        double capacidadBateria, int autonomia) {
        super(marca, modelo, año, precio, numPuertas, tipoCombustible);
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }

    @Override
    public double calcularImpuesto() {
        return precio * 0.05;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto Electrico: " + marca + " " + modelo + " (" + año + ")");
        System.out.println("Precio: $" + precio);
        System.out.println("Puertas: " + numPuertas);
        System.out.println("Capacidad bateria: " + capacidadBateria + " kWh, Autonomia: " + autonomia + " km");
    }

    @Override
    public void cargarBateria() {
        System.out.println("Cargando bateria del auto electrico");
    }

    @Override
    public int getAutonomia() {
        return autonomia;
    }

    @Override
    public void setAutonomia(int autonomia) {
        this.autonomia = autonomia;
    }

    public double getCapacidadBateria() {
        return capacidadBateria;
    }

    public void setCapacidadBateria(double capacidadBateria) {
        this.capacidadBateria = capacidadBateria;
    }
}