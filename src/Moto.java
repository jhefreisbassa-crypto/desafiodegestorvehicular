/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Moto extends Vehiculo implements Transportable {
    private String tipo;

    public Moto(String marca, String modelo, int año) {
        super(marca, modelo, año);
    }

    public Moto(String marca, String modelo, int año, String tipo) {
        super(marca, modelo, año);
        this.tipo = tipo;
    }

    @Override
    public void arrancar() {
        System.out.println("La moto " + marca + " esta rugiendo.");
    }

    @Override
    public void detener() {
        System.out.println("La moto " + marca + " se ha apagado.");
    }

    @Override
    public int capacidadTransporte() {
        return 2;
    }
}