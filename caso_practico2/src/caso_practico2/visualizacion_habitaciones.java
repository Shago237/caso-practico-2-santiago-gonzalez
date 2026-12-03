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
public class visualizacion_habitaciones {
    public static void mostrar() {
        String texto = "";
        for (int i = 4; i >= 0; i--) {
            texto += "--- Piso " + (i + 1) + " ---\n";
            for (int j = 0; j < 5; j++) {
                texto += precarga_Habitaciones.numero[i][j] + " | "
                        + precarga_Habitaciones.estado[i][j] + " | "
                        + precarga_Habitaciones.tipo[i][j] + " | "
                        + precarga_Habitaciones.precio[i][j] + "$\n";
            }
        }

        JOptionPane.showMessageDialog(null, texto,
                "Habitaciones - Hotel San Carlos", JOptionPane.INFORMATION_MESSAGE);
    }
}

    

