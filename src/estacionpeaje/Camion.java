/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estacionpeaje;

/**
 *
 * @author Aprendiz
 */
public class Camion extends Vehiculo {
    private final int ejes;

    public Camion(String placa, int ejes) {
        super(placa);
        this.ejes = ejes;
    }

    @Override
    public int obtenerPeaje() {
        // Ejemplo: El peaje depende del número de ejes
        return 5000 * ejes; 
    }

    @Override
    public String obtenerTipo() {
        return "Camion";
    }

    public int getEjes() {
        return ejes;
    }
}