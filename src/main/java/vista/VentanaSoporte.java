/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vista;
import controlador.ControladorSoporte;
import java.util.Scanner;
/**
 *
 * @author stev1
 */
public class VentanaSoporte {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControladorSoporte controlador = new ControladorSoporte();

        System.out.println("===== SISTEMA DE SOPORTE - CHAIN OF RESPONSIBILITY =====");

        while (true) {
            System.out.println("\nSeleccione el nivel de solicitud:");
            System.out.println("1. Soporte Básico");
            System.out.println("2. Soporte Intermedio");
            System.out.println("3. Soporte Especializado");
            System.out.println("4. Salir");
            System.out.print("Opción: ");

            int opcion = scanner.nextInt();
            if (opcion == 4) {
                System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                break;
            }

            String resultado = controlador.procesarSolicitud(opcion);
            System.out.println("\nResultado: " + resultado);
        }

        scanner.close();
    }
}
