/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import modelo.*;
/**
 *
 * @author stev1
 */
public class ControladorSoporte {
     private SoporteHandler cadena;

    public ControladorSoporte() {
        // Crear los manejadores
        SoporteBasicoHandler basico = new SoporteBasicoHandler();
        SoporteIntermedioHandler intermedio = new SoporteIntermedioHandler();
        SoporteEspecializadoHandler especializado = new SoporteEspecializadoHandler();

        // Formar la cadena
        basico.setSiguiente(intermedio);
        intermedio.setSiguiente(especializado);

        // Punto de inicio de la cadena
        this.cadena = basico;
    }

    public String procesarSolicitud(int nivel) {
        return cadena.manejarSolicitud(nivel);
    }
    
}
