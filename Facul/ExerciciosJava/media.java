package exercicios;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;


public class media {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> notas = new ArrayList<>();

        int op = 0;

        System.out.println("========== \n   Menu" +
                "\n1 - Inserir notas" +
                "\n2 - Ver notas" +
                "\n3 - Média" +
                "\n4 - Situação");


        while (op != 4) {
            op = sc.nextInt();

            switch(op){

                case 1:
                    System.out.print("Informe a quantidade de notas: ");
                    double qtd_notas = sc.nextDouble();

                    for (int i = 0; i < qtd_notas; i++) {
                        System.out.println("Digite a nota " + (i + 1));
                        double nota = sc.nextDouble();
                        notas.add(nota);
                    }
                    break;

                case 2:
                    System.out.println("Suas respectivas notas são: "+notas);
                    break;

                case 3:
                   double soma = 0;
                    for(double n : notas){
                        soma += n;
                    }
                    break;


            }



        }
    }
}
