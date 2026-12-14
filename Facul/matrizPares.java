package exercicios;

import java.util.Scanner;

public class matrizPares {

public static int[] calcular_pares(int [][] matriz, int n) {
    int [] resultados = new int[2];

    for (int i = 0; i < n; i++) {
        for (int c = 0; c < n; c++) {

        if(matriz[i][c] % 2 == 0){
            resultados[0]++;
        }else{
            resultados[1]++;
        }
        }
    }
    return resultados;
}

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a ordem da matriz(N): ");
        int n = sc.nextInt();

        int [][]matriz = new int[n][n];

        System.out.println("Defina os valores da matriz");

        for(int i = 0; i<n ; i++){
            for(int c = 0; c<n; c++){

                System.out.println("Posição ["+i+"]["+c+"]");
                matriz[i][c] = sc.nextInt();
            }
        }

        int [] resultado_obtido = calcular_pares(matriz, n);

        System.out.println("Resultados");
        System.out.println("A quantidade de números pares é: "+resultado_obtido[0]);
        System.out.println("A quantidade de números ímpares é: "+resultado_obtido[1]);

        sc.close();
}


}
