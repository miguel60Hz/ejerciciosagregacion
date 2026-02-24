/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estacionpeaje;

/**
 *
 * @author Aprendiz
 */
public abstract class Vehiculo {
    private final String placa;

    public Vehiculo(String placa) {
        this.placa = placa;
    }

    public abstract int obtenerPeaje();
    public abstract String obtenerTipo();

    public String getPlaca() {
        return placa;
    }
}