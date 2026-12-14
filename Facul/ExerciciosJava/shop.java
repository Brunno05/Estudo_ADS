package exercicios;

import java.util.Scanner;


public class shop {

public static void main (String[] args){

    Scanner sc = new Scanner(System.in);

    int qnt_horas = 0;
    double valor_a_pagar = 0, valor_hora = 0;

    System.out.println("Insira a quantidade de horas: ");
    qnt_horas = sc.nextInt();

    if (qnt_horas <= 0){
        System.out.println("Valor inválido! ");
    } else {
        if (qnt_horas < 3){
            valor_a_pagar += qnt_horas * 8 + 5;
        } else {
            valor_a_pagar += qnt_horas * 12 + 5;
        }
    }

    System.out.println("O valor a ser pago é: "+valor_a_pagar+ " Reais!");

    sc.close();

}
}
