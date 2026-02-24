/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estacionpeaje;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Aprendiz
 */
public class EstacionPeaje {
    private final String nombre;
    private final String departamento;
    private int totalRecolectado;
    
    private final List<Vehiculo> vehiculosRegistrados;

    public EstacionPeaje(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.totalRecolectado = 0;
        this.vehiculosRegistrados = new ArrayList<>();
    }

    public void registrarVehiculo(Vehiculo v) {
        vehiculosRegistrados.add(v);
        totalRecolectado += v.obtenerPeaje();
        
        System.out.println("Registrado: " + v.obtenerTipo() + " | Placa: " + v.getPlaca() + " | Pago: $" + v.obtenerPeaje());
    }

    public void imprimirReporte() {
        System.out.println(" REPORTE DE ESTACIoN DE PEAJE ");
        System.out.println("Estacion: " + nombre + " (" + departamento + ")");
        System.out.println("Total de vehiculos que pasaron: " + vehiculosRegistrados.size());
        System.out.println("Dinero total recolectado: $" + totalRecolectado);
    }
}