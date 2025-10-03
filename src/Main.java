/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Main {
    public static void main(String[] args) {

        Coche miCoche = new Coche("Ford", "Mustang", 2021, 2);
        Moto miMoto = new Moto("Yamaha", "R6", 2023, "Deportiva");
        Camion miCamion = new Camion("Scania", "R-series", 2022, 25.0);

        // Creando un arreglo de vehículos
        Vehiculo[] vehiculos = {miCoche, miMoto, miCamion};

        // Iterando sobre el arreglo y utilizando polimorfismo
        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.arrancar();
            vehiculo.detener();
            System.out.println(vehiculo.getInfo());

            if (vehiculo instanceof Coche) {
                System.out.println(((Coche) vehiculo).getInfo(true));
            }

            System.out.println("Capacidad de transporte: " + ((Transportable) vehiculo).capacidadTransporte());
            System.out.println();
        }
    }
}