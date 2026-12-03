/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso_practico2;

import javax.swing.JOptionPane;

/**
 *
 * @author rener
 */
public class Personal_usu_sistema {

    public static void iniciar() {
        int opcion;
        do {
            String menu = "1. Ver habitaciones\n"
                        + "2. Modificar habitación\n"
                        + "3. Resumen del hotel\n"
                        + "0. Salir";
            String entrada = JOptionPane.showInputDialog(null, menu,
                    "Recepción Hotel San Carlos", JOptionPane.QUESTION_MESSAGE);

            if (entrada == null) {
                opcion = 0; // Cancelar o cerrar la ventana
            } else {
                try {
                    opcion = Integer.parseInt(entrada.trim());
                } catch (NumberFormatException e) {
                    opcion = -1;
                }
            }

            switch (opcion) {
                case 1 -> visualizacion_habitaciones.mostrar();
                case 2 -> modificacion_habitaciones.modificar();
                case 3 -> resumen_hotel.mostrar();
                case 0 -> JOptionPane.showMessageDialog(null, "Hasta luego.");
                default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } while (opcion != 0);
    }
}     
    
    
    

