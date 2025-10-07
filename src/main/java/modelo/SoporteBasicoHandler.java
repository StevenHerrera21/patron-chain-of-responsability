/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author stev1
 */
public class SoporteBasicoHandler extends SoporteHandler {

    @Override
    public String manejarSolicitud(int nivel) {
        if (nivel == 1) {
            return "Soporte Básico: Se resolvió el problema simple del usuario.";
        } else if (siguiente != null) {
            return siguiente.manejarSolicitud(nivel);
        } else {
            return "Ningún nivel pudo manejar la solicitud.";
        }
    }
}
