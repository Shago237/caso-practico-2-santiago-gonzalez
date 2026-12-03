/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso_practico2;

/**
 *
 * @author rener
 */
public class resumen_hotel {
    public static void mostrar() {
        int libres = 0, ocupadas = 0, sucias = 0, total = 0;
        int ganancia = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                total++;
                String e = precarga_Habitaciones.estado[i][j];
                if (e.equals(precarga_Habitaciones.LIBRE)) {
                    libres++;
                } else if (e.equals(precarga_Habitaciones.OCUPADA)) {
                    ocupadas++;
                    ganancia += precarga_Habitaciones.precio[i][j];
                } else if (e.equals(precarga_Habitaciones.SUCIA)) {
                    sucias++;
                }
            }
        }

        System.out.println("\n=== RESUMEN DEL HOTEL ===");
        System.out.println("Total de habitaciones: " + total);
        System.out.printf("Libres:   %d (%.1f%%)%n", libres, libres * 100.0 / total);
        System.out.printf("Ocupadas: %d (%.1f%%)%n", ocupadas, ocupadas * 100.0 / total);
        System.out.printf("Sucias:   %d (%.1f%%)%n", sucias, sucias * 100.0 / total);
        System.out.println("Ganancia actual: " + ganancia + "$");
    }     
}
