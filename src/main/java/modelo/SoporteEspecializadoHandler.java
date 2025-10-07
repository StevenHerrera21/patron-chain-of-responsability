/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author stev1
 */
public class SoporteEspecializadoHandler extends SoporteHandler {

    @Override
    public String manejarSolicitud(int nivel) {
        if (nivel == 3) {
            return "Soporte Especializado: Se resolvió el problema de red o hardware.";
        } else if (siguiente != null) {
            return siguiente.manejarSolicitud(nivel);
        } else {
            return "Ningún nivel pudo manejar la solicitud.";
        }
    }
}
