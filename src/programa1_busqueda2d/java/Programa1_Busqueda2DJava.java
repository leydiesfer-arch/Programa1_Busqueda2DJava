/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programa1_busqueda2d.java;

/**
 *
 * @author leydiesfer-arch
 */
public class Programa1_Busqueda2DJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                   int[][] matriz = {
            {5, 4, 7},
            {2, 8, 9},
            {1, 6, 3}
        };

        int valorbuscado = 6;
        int filaencontrada = -1;
        int columnaencontrada = -1;

        outer:
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valorbuscado) {
                    filaencontrada = i;
                    columnaencontrada = j;
                    break outer;
                }
            }
        }

        if (filaencontrada == -1) {
            System.out.println("El valor " + valorbuscado + " no se encontró en la matriz.");
        } else {
            System.out.println("El valor " + valorbuscado + " se encontró en la posición [" + filaencontrada + ", " + columnaencontrada + "]");
        }
    }
}  


 