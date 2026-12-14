package exercicios;


import java.util.Scanner;


public class fabrica {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int total_pecas_refugo = 0, total_pecas_pesadas = 0;

        for (int prensa = 1;prensa <= 30;prensa++){
            System.out.println("\n============ Iniciando verificação de prensa número: " +
                    +prensa+" ============");

            double peso_padrao_total = 0;
            double qnt_peso_padrao = 0;
            int numero_peca = 1;

            while(true){

                System.out.println("\nDigite o peso em gramas da peça ("+numero_peca+") " +
                        "em gramas ( ou 0 para encerrar )");
                double peso = sc.nextDouble();

                if (peso == 0){
                    break;
                }

                if (peso < 0){
                    System.out.println("Não é permitido valores negativos!");
                    continue;
                }

                if (peso < 500){
                    System.out.println("Peça abaixo do padrão, " +
                            "encaminhar para refugo!");
                    total_pecas_refugo++;

                } else if (peso > 2000) {
                    System.out.println("Atenção, peça acima do padrão, " +
                            "encaminhar para revisão!");

                }else{
                    peso_padrao_total += peso;
                    qnt_peso_padrao++;
                }

                if (peso > 1500) {
                    System.out.println( "Atenção, " +
                            "necessário cuidado para movimentação da peça!");
                    total_pecas_pesadas++;
                }
                numero_peca++;
            }

            if (qnt_peso_padrao > 0){
                double media = peso_padrao_total / qnt_peso_padrao;
                System.out.printf("A média das peças padrão foram: %.2f gramas\n ",media);
            }else{
                System.out.println("Nenhum peso padrão registrado!");
            }

        }

        System.out.println("\n========= Resumo =========");
        System.out.println("Total de peça(s) enviada(s) para refugo: " +
                +total_pecas_refugo);
        System.out.println("Total de peça(s) pesada(s) do dia: "
                +total_pecas_pesadas);


    }


}

