/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author sergi
 */
public class Lancha extends Barco implements Electrico {
    protected boolean motorElectrico;

    public Lancha(String marca, String modelo, int año, double precio, double eslora, double calado, boolean motorElectrico) {
        super(marca, modelo, año, precio, eslora, calado);
        this.motorElectrico = motorElectrico;
    }

    public boolean isMotorElectrico() {
        return motorElectrico;
    }

    public void setMotorElectrico(boolean motorElectrico) {
        this.motorElectrico = motorElectrico;
    }

    @Override
    public double calcularImpuesto() {
        double impuestoBase = super.calcularImpuesto();
        return motorElectrico ? impuestoBase * 0.8 : impuestoBase;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Lancha: " + marca + " " + modelo + " (" + año + ")");
        System.out.println("Precio: $" + precio);
        System.out.println("Eslora: " + eslora + "m, Calado: " + calado + "m");
        System.out.println("Motor electrico: " + (motorElectrico ? "Sí" : "No"));
    }

    @Override
    public void cargarBateria() {
        if (motorElectrico) {
            System.out.println("Cargando bateria de la lancha electrica");
        }
    }

    @Override
    public int getAutonomia() {
        return motorElectrico ? 100 : 0;
    }

    @Override
    public void setAutonomia(int autonomia) {
       
    }
}