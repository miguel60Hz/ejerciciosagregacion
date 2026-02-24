/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estacionpeaje;

/**
 *
 * @author Aprendiz
 */
public class Carro extends Vehiculo {
    
    public Carro(String placa) {
        super(placa);
    }

    @Override
    public int obtenerPeaje() {
        return 10000;
    }

    @Override
    public String obtenerTipo() {
        return "Carro";
    }
}