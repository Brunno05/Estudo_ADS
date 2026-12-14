package exercicios;

import java.util.Scanner;

public class matriz_3 {

    public static void menu(){
        System.out.println("===== Menu =====");
        System.out.println("(1) Faturamento total");
        System.out.println("(2) Nome da categoria com maior faturamento");
        System.out.println("(3) Percentual de categorias com faturamento menor que um determinado valor");
        System.out.println("(4) Sair");
    }

    public static double faturamento_total(double[] faturamentos) {
        double total = 0;

        for (int i = 0; i < 5; i++) {
            total += faturamentos[i];
        }
        return total;
    }

    public static double maior_faturamento(double[] faturamentos) {
        double maior = faturamentos[0];

        for (int i = 0; i < 5; i++) {
            if (faturamentos[i] > maior) {
                maior = faturamentos[i];
            }
        }
    return maior;
    }

    public static double percentual(double[] faturamentos, double valor_inserido) {
        int contador = 0;

        for (int i = 0; i < 5; i++) {
            if (faturamentos[i] < valor_inserido) {
                contador++;
            }
        }
        return (contador / 5.0) * 100;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String[] categorias = {"Eletrônicos","Vestuário","Alimentos","Livros","Cosméticos"};
        double[] faturamentos = new double[5];

        System.out.println("Faturamento mensal");
        for(int i=0;i<5;i++){
            System.out.println("Informe o faturamento da categoria de: "+categorias[i]);
            faturamentos[i] = sc.nextDouble();
        }
        sc.nextLine();

        int opcao = 0;

        do{
            menu();
            System.out.println();

            System.out.println("Escolha uma opção: ");
            opcao = sc.nextInt();

            sc.nextLine();

            switch (opcao){
                case 1:
                    double total = faturamento_total(faturamentos);
                    System.out.println("O faturamento total das categorias é: R$ "+total);
                    break;

                case 2:
                    double maior_fat = maior_faturamento(faturamentos);
                    System.out.println("O maior faturamento registrado foi: R$ "+maior_fat);
                    System.out.println("Categorias com esse faturamento: ");

                    for(int i=0;i<5;i++){
                        if(faturamentos[i] == maior_fat){
                            System.out.println("["+categorias[i]+"]");
                        }
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Digite um valor limite: ");
                    double valor_inserido = sc.nextDouble();

                    double porcentual_obtido = percentual(faturamentos, valor_inserido);
                    System.out.println("O porcentual das categorias é : R$ "+porcentual_obtido+"%"   );
                    break;

                case 4:
                    System.out.println("Saindo do programa");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }while(opcao!=4);


    }
}
