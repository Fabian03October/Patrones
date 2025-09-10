/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author sergi
 */
public class Camion extends Vehiculo {
    protected double capacidadCarga;
    protected int ejes;

    public Camion(String marca, String modelo, int año, double precio, double capacidadCarga, int ejes) {
        super(marca, modelo, año, precio);
        this.capacidadCarga = capacidadCarga;
        this.ejes = ejes;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public int getEjes() {
        return ejes;
    }

    public void setEjes(int ejes) {
        this.ejes = ejes;
    }

    @Override
    public double calcularImpuesto() {
        return precio * 0.12;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Camion: " + marca + " " + modelo + " (" + año + ")");
        System.out.println("Precio: $" + precio);
        System.out.println("Capacidad de carga: " + capacidadCarga + " ton, Ejes: " + ejes);
    }
}