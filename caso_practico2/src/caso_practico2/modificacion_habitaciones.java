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
class modificacion_habitaciones {
    

    public static void modificar() {
        int buscado = leerEntero("Número de habitación:");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (precarga_Habitaciones.numero[i][j] == buscado) {
                    cambiar(i, j);
                    return;
                }
            }
        }
        System.out.println("Habitación no encontrada.");
    }

    private static void cambiar(int i, int j) {
        System.out.println("Actual: " + precarga_Habitaciones.numero[i][j] + " | "
                + precarga_Habitaciones.estado[i][j] + " | "
                + precarga_Habitaciones.tipo[i][j] + " | "
                + precarga_Habitaciones.precio[i][j] + "$");

        int e = leerEntero("Nuevo estado (1=Libre, 2=Ocupada, 3=Sucia, 0=sin cambio):");
        if (e == 1) precarga_Habitaciones.estado[i][j] = precarga_Habitaciones.LIBRE;
        else if (e == 2) precarga_Habitaciones.estado[i][j] = precarga_Habitaciones.OCUPADA;
        else if (e == 3) precarga_Habitaciones.estado[i][j] = precarga_Habitaciones.SUCIA;

        int t = leerEntero("Nuevo tipo (1=Simple, 2=Doble, 0=sin cambio):");
        if (t == 1) precarga_Habitaciones.tipo[i][j] = precarga_Habitaciones.SIMPLE;
        else if (t == 2) precarga_Habitaciones.tipo[i][j] = precarga_Habitaciones.DOBLE;

        int p = leerEntero("Nuevo precio por noche (0=sin cambio):");
        if (p > 0) precarga_Habitaciones.precio[i][j] = p;

        System.out.println("Habitación actualizada.");
    }

    /** Devuelve el número escrito, o 0 si se cancela o no es válido. */
    private static int leerEntero(String mensaje) {
        String entrada = JOptionPane.showInputDialog(mensaje);
        try {
            return Integer.parseInt(entrada.trim());
        } catch (Exception ex) {
            return 0;
        }
    }
}
