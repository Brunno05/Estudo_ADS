package exercicios;

import java.util.Scanner;

public class matriz_2 {

    public static void menu(){
        System.out.println("===== MENU =====");
        System.out.println("(1) Consultar salário de um funcionário");
        System.out.println("(2) Calcular total da folha de pagamento");
        System.out.println("(3) Encontrar funcionário(s) com maior salário");
        System.out.println("(4) Listar todos os funcionários");
        System.out.println("(5) Calcular média salarial");
        System.out.println("(6) Percentual de salários maiores que um determinado valor");
        System.out.println("(7) Sair");
    }

    public static double buscar_salario(String [] nomes, double [] salarios, String nome_desejado){
        for (int i=0;i<10;i++){
            if(nomes[i].equalsIgnoreCase(nome_desejado)){
                return salarios[i];
            }
        }
        return -1;
    }

    public static double calcular_folha(double [] salarios){
      double total = 0;
      for(int i=0; i < 10;i++){
          total = total + salarios[i];
      }
      return total;
    }

    public static double achar_maior_salario(double [] salarios){
        double maior_salario = 0;

        for(int i=0;i < 10;i++){
            if(salarios[i] > maior_salario){
                maior_salario = salarios[i];
            }
        }
        return maior_salario;
    }

    public static void lista_funcionarios(String [] nomes, double [] salarios){
        for(int i=0;i<10;i++){
            System.out.println("Funcionário(a): "+nomes[i]+"\nSalário: R$"+salarios[i]);
        }
        System.out.println();
    }

    public static double calcular_media(double [] salarios, double valor_definido){
        double soma = 0;
        int contador = 0;

        for(int i=0;i<10;i++){
            if(salarios[i] <= valor_definido){
                soma += salarios[i];
                contador++;
            }
        }
        if(contador==0){
            return 0;
        }
        return (soma / contador);
    }

    public static double calcular_percentual(double [] salarios, double valor_definido) {

        int contador = 0;

        for (int i = 0; i < 10; i++) {
            if (salarios[i] > valor_definido) {
                contador++;
            }
        }
        return (contador / 10.0) * 100;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String [] nomes = new String[10];
        double [] salarios = new double[10];

        System.out.println("================");
        System.out.println("Cadastro de funcionários");
        for (int i = 0; i < 10; i ++){
            System.out.print("Digite o nome do ["+(i+1)+"] funcionário: ");
            nomes[i] = sc.nextLine();

            System.out.print("Digite o salário de ["+nomes[i]+"]: ");
            salarios[i] = sc.nextDouble();
            System.out.println();

            sc.nextLine();
        }

        int opcao = 0;
    do{
        menu();
        System.out.println();
        System.out.print("Escolha uma opção: ");
        opcao = sc.nextInt();

        sc.nextLine();

        switch (opcao){

            case 1:
                System.out.println("Opção 1 selecionada");
                System.out.print("Digite o nome da pessoa que deseja saber o salário: ");
                String nome_desejado = sc.nextLine();

                double resultado = buscar_salario(nomes, salarios, nome_desejado);
                System.out.println("O salário da pessoa "+nome_desejado+" é: "+resultado);
                break;

            case 2:
                System.out.println("Opção 2 selecionada");
                double resultado_folha = calcular_folha(salarios);
                System.out.println("O salário total da folha é: R$ "+resultado_folha);
                break;

            case 3:
                System.out.print("Opção 3 selecionada");
                double maior_salario_achado = achar_maior_salario(salarios);

                System.out.println("O maior salário encontrado foi: R$ "+maior_salario_achado);
                System.out.println("Funcionários com esse salario");

                for(int i=0;i<10;i++){
                    if(salarios[i] == maior_salario_achado){
                        System.out.println("["+nomes[i]+"]");
                    }
                }
                System.out.println();
                break;

            case 4:
                System.out.print("Opção 4 selecionada");
                System.out.println("Segue abaixo a lista de funcionários e seus respectivos salários");

                lista_funcionarios(nomes, salarios);
                break;

            case 5:
                System.out.print("Opção 5 selecionada");
                System.out.print("Digite um valor de salário referencial: ");
                double valor_definido = sc.nextDouble();
                double resultado_media = calcular_media(salarios, valor_definido);

                System.out.println("A média salarial do valor definido "+valor_definido+" é: R$ "+resultado_media);
                break;

            case 6:
                System.out.print("Opção 6 selecionada");
                System.out.print("Digite o valor limite para calcular o percentual: ");
                double valor_ref_percentual = sc.nextDouble();

                double resultado_percentual = calcular_percentual(salarios, valor_ref_percentual);
                System.out.println("O percentual de funcionários com salário maior que R$ " + valor_ref_percentual + " é: " + resultado_percentual + "%");
                break;


            case 7:
                System.out.print("Saindo do programa...");
                break;
            default:
                System.out.println("Opção inválida");
        }

    }while (opcao != 7);

    }
}
