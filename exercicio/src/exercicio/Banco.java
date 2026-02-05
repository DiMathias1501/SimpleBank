package exercicio;
import java.util.Locale;
import java.util.Scanner;
import dados.Obj;

public class Banco {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        boolean sistemaAtivo = true;

        while (sistemaAtivo) { 
            System.out.println("\n=== CADASTRO DE NOVA CONTA ===");

            
            String number;
            do {
                System.out.print("Digite o número da conta (4 dígitos): ");
                number = sc.nextLine();
            } while (!number.matches("\\d{4}"));

            System.out.print("Digite o nome do titular: ");
            String name = sc.nextLine();

            
            double initialDeposit = 0.0;
            char option;
            do {
                System.out.print("Deseja fazer um depósito inicial (S/N)? ");
                option = sc.nextLine().toUpperCase().charAt(0);

                if (option == 'S') {
                    System.out.print("Digite o valor do depósito inicial: ");
                    initialDeposit = sc.nextDouble();
                    sc.nextLine(); 
                } else if (option == 'N') {
                    System.out.println("Nenhum depósito inicial será feito. Saldo: R$ 0,00");
                } else {
                    System.out.println("Opção inválida. Digite S ou N.");
                }

            } while (option != 'S' && option != 'N');

            Obj account = new Obj(number, name, initialDeposit);
            System.out.println("\nConta criada com sucesso!");
            account.printAccount();

            
            boolean contaAtiva = true;
            while (contaAtiva) {
                System.out.println("\n====== MENU ======");
                System.out.println("1 - Depositar");
                System.out.println("2 - Sacar");
                System.out.println("3 - Ver dados da conta");
                System.out.println("4 - Sair");
                System.out.print("Escolha uma opção: ");
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.print("Valor para depósito: ");
                        double valorDeposito = sc.nextDouble();            
                        sc.nextLine(); 
                        account.deposit(valorDeposito);
                        System.out.println("Depósito realizado.");
                        account.printAccount();
                        break;

                    case 2:
                        System.out.print("Valor para saque: ");
                        double valorSaque = sc.nextDouble();
                        sc.nextLine(); 
                        account.withdraw(valorSaque);
                        System.out.println("Saque realizado (taxa de R$5 aplicada).");
                        account.printAccount();
                        break;

                    case 3:
                        account.printAccount();
                        break;

                    case 4:
                        System.out.println("\nVocê saiu da conta.");
                        char reinicio;
                        do {
                            System.out.print("Deseja criar uma nova conta? (S/N): ");
                            reinicio = sc.nextLine().toUpperCase().charAt(0);
                            if (reinicio == 'S') {
                                contaAtiva = false; 
                            } else if (reinicio == 'N') {
                                contaAtiva = false;
                                sistemaAtivo = false; 
                            } else {
                                System.out.println("Opção inválida. Digite S ou N.");
                            }
                        } while (reinicio != 'S' && reinicio != 'N');
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }
            }
        }

        System.out.println("\nSistema encerrado. Obrigado por usar nosso banco!");
        sc.close(); 
    }
}
