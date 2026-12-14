package exercicios;

import java.util.Scanner;

public class matriz {

    public static void mostrar_matriz(int[][] matriz) {
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {

                System.out.print(matriz[linha][coluna] + " ");
            }
            System.out.println();
        }
    }

    public static void mostrar_linha_especifica(int[][] matriz, int linha_escolhida) {
        if (linha_escolhida >= 0 && linha_escolhida < 3) {
            for (int coluna = 0; coluna < 3; coluna++) {
                System.out.print(matriz[linha_escolhida][coluna] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Linha inválida");
        }
    }

    public static void mostrar_coluna_especifica(int[][] matriz, int coluna_escolhida) {
        if (coluna_escolhida >= 0 && coluna_escolhida < 3) {
            for (int linha = 0; linha < 3; linha++) {
                System.out.print(matriz[linha][coluna_escolhida] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Coluna inválida");
        }
    }

    public static void mostrar_diagonal_primaria (int[][] matriz){
        for (int i = 0; i < 3; i++) {
            System.out.print(matriz[i][i] + " , ");
        }
        System.out.println();
    }

    public static void mostrar_diagonal_secundaria(int[][] matriz){
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                if (linha + coluna == 2) {
                    System.out.print(matriz[linha][coluna] + " , ");
                }
            }
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];


        System.out.println("Preenchimento matriz");
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {

                System.out.print("Digite o elemento da linha [" + linha + "] e coluna [" + coluna + "]: ");
                matriz[linha][coluna] = sc.nextInt();
            }
        }

        System.out.println("=================");
        System.out.println("Mostrando resultados");
        mostrar_matriz(matriz);
        System.out.println();

        System.out.println("=================");
        System.out.print("Deseja ver qual linha (0 a 2): ");
        int linha_escolhida = sc.nextInt();
        mostrar_linha_especifica(matriz, linha_escolhida);
        System.out.println();

        System.out.print("Deseja ver qual coluna (0 a 2): ");
        int coluna_escolhida = sc.nextInt();
        mostrar_coluna_especifica(matriz, coluna_escolhida);
        System.out.println();

        System.out.println("Diagonal principal");
        mostrar_diagonal_primaria(matriz);
        System.out.println();

        System.out.println("Diagonal secundária");
        mostrar_diagonal_secundaria(matriz);
        System.out.println();


    }
}






