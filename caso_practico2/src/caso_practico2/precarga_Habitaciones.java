/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso_practico2;

/**
 *
 * @author rener
 */
public class precarga_Habitaciones {
    public static final String LIBRE = "Libre";
    public static final String OCUPADA = "Ocupada";
    public static final String SUCIA = "Sucia";
    public static final String SIMPLE = "Simple";
    public static final String DOBLE = "Doble";

    public static int[][] numero = new int[5][5];
    public static String[][] estado = new String[5][5];
    public static String[][] tipo = new String[5][5];
    public static int[][] precio = new int[5][5];

    public static void cargar() {
        String L = LIBRE, O = OCUPADA, S = SUCIA, SI = SIMPLE, D = DOBLE;

        String[][] est = {
            {L, L, L, L, S},   // piso 1
            {L, L, L, L, S},   // piso 2
            {S, L, L, L, S},   // piso 3
            {O, L, L, L, S},   // piso 4
            {L, L, L, L, S}    // piso 5
        };
        String[][] tip = {
            {SI, D, SI, D, SI},
            {SI, D, SI, D, SI},
            {D, D, SI, D, SI},
            {SI, D, SI, D, SI},
            {SI, D, SI, D, SI}
        };
        int[][] pre = {
            {30, 30, 30, 30, 40},
            {40, 40, 40, 40, 40},
            {50, 60, 40, 30, 40},
            {50, 60, 40, 40, 40},
            {50, 60, 40, 40, 40}
        };

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                numero[i][j] = (i + 1) * 100 + (j + 1);
                estado[i][j] = est[i][j];
                tipo[i][j] = tip[i][j];
                precio[i][j] = pre[i][j];
            }
        }
    }
}
