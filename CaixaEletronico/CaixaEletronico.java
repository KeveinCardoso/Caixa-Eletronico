
import java.util.Scanner;

class Cliente {
    String conta;
    String senha;
    double saldo;

    Cliente(String conta, String senha, double saldo) {
        this.conta = conta;
        this.senha = senha;
        this.saldo = saldo;
    }
}

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criando alguns clientes para simulação
        Cliente[] clientes = {
            new Cliente("123", "1111", 500.0),
            new Cliente("456", "2222", 1000.0),
            new Cliente("789", "3333", 50.0)
        };

        Cliente clienteLogado = null;

        // ===== LOGIN =====
        System.out.println("=== CAIXA ELETRÔNICO ===");
        System.out.print("Digite o número da conta: ");
        String conta = sc.nextLine();
        System.out.print("Digite a senha: ");
        String senha = sc.nextLine();

        // Verificando conta e senha
        for (Cliente c : clientes) {
            if (c.conta.equals(conta) && c.senha.equals(senha)) {
                clienteLogado = c;
                break;
            }
        }

        if (clienteLogado == null) {
            System.out.println("Conta ou senha inválida! Encerrando...");
            sc.close();
            return;
        }

        System.out.println("\nLogin realizado com sucesso!");

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar saldo");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Digite o valor para depósito: ");
                double deposito = sc.nextDouble();
                if (deposito > 0) {
                    clienteLogado.saldo += deposito;
                    System.out.println("Depósito realizado com sucesso!");
                } else {
                    System.out.println("Valor inválido!");
                }
            } 
            else if (opcao == 2) {
                System.out.print("Digite o valor para saque: ");
                double saque = sc.nextDouble();
                if (saque > 0 && saque <= clienteLogado.saldo) {
                    clienteLogado.saldo -= saque;
                    System.out.println("Saque realizado com sucesso!");
                } else {
                    System.out.println("Saldo insuficiente ou valor inválido!");
                }
            } 
            else if (opcao == 3) {
                System.out.printf("Seu saldo atual é: R$ %.2f\n", clienteLogado.saldo);
            } 
            else if (opcao == 4) {
                System.out.println("Saindo... Obrigado por usar nosso caixa!");
                break; // encerra o loop
            } 
            else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }

        sc.close();
    }
}