package exercicios;

import java.util.Scanner;

public class rh {

public static void main(String[] args){

    Scanner sc = new Scanner(System.in);

    int qnt_eliminados = 0, qnt_candidatos = 0;
    double nota = 0, media = 0, soma_notas_fase = 0, soma_nota_total = 0;


    System.out.println("Digite o valor da nota do candidato (-1 cancela o programa): ");
    nota = sc.nextDouble();

    while(nota != -1){


        if(nota < 0 || nota > 100){
            System.out.println("Valor inválido!");
        }else{

            soma_nota_total += nota;
            qnt_candidatos++;

            if(nota <= 80){
                System.out.println("Eliminado!");
                qnt_eliminados++;
            }else{
                System.out.println("Aprovado para a próxima fase");
                soma_notas_fase += nota;
            }
            if(nota > 95){
                System.out.println("Atenção: Potencial de Liderança Técnica!");
            }

        }

        System.out.println("Digite o valor da nota do candidato (-1 cancela o programa): ");
        nota = sc.nextDouble();


    }
    if(qnt_candidatos > 0) {

        media = soma_nota_total/qnt_candidatos;

        System.out.println("A quantidade de candidatos eliminados foi: " + qnt_eliminados);
        System.out.println("O somatório das notas dos candidatos classificados para a próxima fase é: "
                + soma_notas_fase);
        System.out.printf("A média das notas dos candidatos foi: %.2f\n", media);
    } else{
        System.out.println("Nenhuma nota inserida!");
    }




}

}
