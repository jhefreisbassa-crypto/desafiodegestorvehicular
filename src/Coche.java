/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Coche extends Vehiculo implements Transportable {
    private int numeroPuertas;

    public Coche(String marca, String modelo, int año, int numeroPuertas) {
        super(marca, modelo, año);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void arrancar() {
        System.out.println("El coche " + marca + " esta arrancando.");
    }

    @Override
    public void detener() {
        System.out.println("El coche " + marca + " se ha detenido.");
    }

    @Override
    public int capacidadTransporte() {
        return 5;
    }

    public String getInfo(boolean incluirDetalles) {
        if (incluirDetalles) {
            return super.getInfo() + " Detalles del coche: " + numeroPuertas + " puertas";
        } else {
            return super.getInfo();
        }
    }
}
