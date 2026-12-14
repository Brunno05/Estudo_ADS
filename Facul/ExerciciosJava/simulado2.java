package exercicios;

import java.util.Scanner;

public class simulado2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a ordem da matriz (N): ");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];


        for (int i = 0; i < n; i++) {
            for (int c = 0; c < n; c++) {

                if ((i+c)%2==0) {
                   matriz[i][c] = 1;

                } else {
                    matriz[i][c] = 0;
                }
            }
        }

        System.out.println("Matriz Obtida");
        System.out.println();

        for (int i = 0; i < n; i++) {
            for (int c = 0; c < n; c++) {

                if(matriz[i][c] == 1){
                    System.out.print("#");
                }else{
                    System.out.print(".");
                }

             //   System.out.print(matriz[i][c]+" ");
            }
            System.out.println();
        }
    }
}
