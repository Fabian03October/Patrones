/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author sergi
 */
public class Auto extends Vehiculo {
    protected int numPuertas;
    protected String tipoCombustible;

    public Auto(String marca, String modelo, int año, double precio, int numPuertas, String tipoCombustible) {
        super(marca, modelo, año, precio);
        this.numPuertas = numPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) {
        this.numPuertas = numPuertas;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public double calcularImpuesto() {
        return precio * 0.10;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto: " + marca + " " + modelo + " (" + año + ")");
        System.out.println("Precio: $" + precio);
        System.out.println("Puertas: " + numPuertas + ", Combustible: " + tipoCombustible);
    }
}