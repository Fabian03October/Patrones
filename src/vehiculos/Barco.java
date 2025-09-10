/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author sergi
 */
public class Barco extends Vehiculo implements Navegable {
    protected double eslora;
    protected double calado;

    public Barco(String marca, String modelo, int año, double precio, double eslora, double calado) {
        super(marca, modelo, año, precio);
        this.eslora = eslora;
        this.calado = calado;
    }

    public double getEslora() {
        return eslora;
    }

    public void setEslora(double eslora) {
        this.eslora = eslora;
    }

    public double getCalado() {
        return calado;
    }

    public void setCalado(double calado) {
        this.calado = calado;
    }

    @Override
    public double calcularImpuesto() {
        return precio * 0.15;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Barco: " + marca + " " + modelo + " (" + año + ")");
        System.out.println("Precio: $" + precio);
        System.out.println("Eslora: " + eslora + "m, Calado: " + calado + "m");
    }

    @Override
    public void navegar() {
        System.out.println("El barco esta navegando");
    }
}