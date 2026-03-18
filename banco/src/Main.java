import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome;
        double saldo;
        double transferir;
        double deposito;
        int opcao = 0;

        System.out.println("Digite o seu nome: ");
        nome = scanner.nextLine();

        System.out.println("Digite seu saldo atual: ");
        saldo = scanner.nextDouble();


        System.out.println("Dados inicias do cliente");
        System.out.println("Nome: " + nome);
        System.out.println("Saldo: " + saldo);
        System.out.println("Tipo conta: Corrente");
        System.out.println("*******************************");

        String menu = """
                Digite sua opção!
                
                1- Consultar saldo
                2- Transferir
                3- Depositar
                4 - Sair
                """;

        while (opcao != 4) {
            System.out.println(menu);
            opcao = scanner.nextInt();

            if(opcao == 1){
                System.out.println("Seu saldo: "+saldo);
            }
            else if(opcao == 2){
                System.out.println("Quanto você deseja transferir? ");
                transferir = scanner.nextDouble();
                if(transferir > saldo){
                    System.out.println("Não há saldo suficiente");
                }else{
                    saldo -= transferir;
                    System.out.println("Saldo atual após transferência: " +saldo);
                }
            }
            else if(opcao == 3){
                System.out.println("Valor do depósito: ");
                deposito = scanner.nextDouble();
                saldo += deposito;
                System.out.println("Saldo atual após depósito: " + saldo);
            } else if (opcao != 4) {
                System.out.println("Opção inválida!");
            }
        }
    }
}