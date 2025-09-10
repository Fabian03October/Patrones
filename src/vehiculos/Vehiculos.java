/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehiculos;

/**
 *
 * @author sergi
 */
public class Vehiculos {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION DE VEHICULOS RANGERS ===\n");
        
        
        Auto auto1 = new Auto("Toyota", "Corolla", 2022, 25000.0, 4, "Gasolina");
        Camion camion1 = new Camion("Volvo", "FH16", 2021, 80000.0, 20.5, 3);
        Barco barco1 = new Barco("Sea Ray", "Sundancer", 2020, 120000.0, 12.5, 2.8);
        AutoElectrico autoElectrico1 = new AutoElectrico("Tesla", "Model 3", 2023, 45000.0, 4, "Electrico", 75.0, 450);
        Lancha lancha1 = new Lancha("Yamaha", "242X", 2022, 65000.0, 7.3, 1.2, true);
        Lancha lancha2 = new Lancha("Boston Whaler", "170 Montauk", 2021, 35000.0, 5.2, 0.9, false);
        
        
        System.out.println("=== INFORMACION DE VEHICULOS ===");
        auto1.mostrarInfo();
        System.out.println("Impuesto: $" + auto1.calcularImpuesto());
        System.out.println();
        
        camion1.mostrarInfo();
        System.out.println("Impuesto: $" + camion1.calcularImpuesto());
        System.out.println();
        
        barco1.mostrarInfo();
        System.out.println("Impuesto: $" + barco1.calcularImpuesto());
        barco1.navegar();
        System.out.println();
        
        autoElectrico1.mostrarInfo();
        System.out.println("Impuesto: $" + autoElectrico1.calcularImpuesto());
        autoElectrico1.cargarBateria();
        System.out.println("Autonomia: " + autoElectrico1.getAutonomia() + " km");
        System.out.println();
        
        lancha1.mostrarInfo();
        System.out.println("Impuesto: $" + lancha1.calcularImpuesto());
        lancha1.cargarBateria();
        lancha1.navegar();
        System.out.println("Autonomia: " + lancha1.getAutonomia() + " km");
        System.out.println();
        
        lancha2.mostrarInfo();
        System.out.println("Impuesto: $" + lancha2.calcularImpuesto());
        lancha2.navegar();
        System.out.println();
        
        // Ejemplo de uso de la clase Renta
        System.out.println("=== SISTEMA DE RENTA DE VEHICULOS ===");
        
        // Crear rentas de diferentes vehículos
        Renta renta1 = new Renta(auto1, "Juan Pérez", "555-1234", 
                                 java.time.LocalDate.now(), 
                                 java.time.LocalDate.now().plusDays(5), 
                                 50.0);
        
        Renta renta2 = new Renta(autoElectrico1, "María García", "555-5678", 
                                 java.time.LocalDate.now().plusDays(1), 
                                 java.time.LocalDate.now().plusDays(7), 
                                 75.0);
        
        Renta renta3 = new Renta(barco1, "Carlos López", "555-9012", 
                                 java.time.LocalDate.now(), 
                                 java.time.LocalDate.now().plusDays(3), 
                                 200.0);
        
        // Mostrar información de las rentas
        renta1.mostrarInfoRenta();
        System.out.println();
        
        renta2.mostrarInfoRenta();
        System.out.println();
        
        renta3.mostrarInfoRenta();
        System.out.println();
        
        // Ejemplo de extender una renta
        System.out.println("Extendiendo la renta del auto eléctrico por 3 días más...");
        renta2.extenderRenta(java.time.LocalDate.now().plusDays(10));
        renta2.mostrarInfoRenta();
        System.out.println();
        
        // Ejemplo de finalizar una renta
        System.out.println("Finalizando la renta del barco...");
        renta3.finalizarRenta();
        renta3.mostrarInfoRenta();
    }
}