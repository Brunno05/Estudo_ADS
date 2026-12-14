package exercicios;

import java.util.Scanner;

public class simulado {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a ordem da matriz (N): ");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];


        for (int i = 0; i < n; i++) {
            for (int c = 0; c < n; c++) {

                if (c >= i) {
                    matriz[i][c] = i;
                } else {
                    matriz[i][c] = 0;
                }
            }
        }

        System.out.println("Matriz Obtida");
        System.out.println();

        for (int i = 0; i < n; i++) {
            for (int c = 0; c < n; c++) {

                System.out.print(matriz[i][c]+" ");
            }
            System.out.println();
        }
    }
}
