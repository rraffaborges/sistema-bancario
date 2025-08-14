import java.util.Scanner;

public class Main {
    // Códigos ANSI para cores no console
    public static final String RESET = "\u001B[0m";
    public static final String VERDE = "\u001B[32m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String AMARELO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String CIANO = "\u001B[36m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();
        int opcao = -1;

        while (opcao != 6) {
            System.out.println(AZUL + "\n===== MENU BANCO =====" + RESET);
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Listar contas");
            System.out.println("5 - Consultar saldo");
            System.out.println("6 - Sair");
            System.out.print(AMARELO + "Escolha: " + RESET);

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(VERMELHO + "Entrada inválida. Digite um número de 1 a 6." + RESET);
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println(CIANO + "\n--- Criar Conta ---" + RESET);
                    System.out.print("Número da conta: ");
                    String numero = sc.nextLine().trim();

                    if (banco.buscarConta(numero) != null) {
                        System.out.println(VERMELHO + "❌ Já existe uma conta com esse número!" + RESET);
                        break;
                    }

                    System.out.print("Titular: ");
                    String titular = sc.nextLine().trim();

                    System.out.print("Tipo (1 - Corrente, 2 - Poupança): ");
                    int tipo;
                    try {
                        tipo = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println(VERMELHO + "Tipo inválido!" + RESET);
                        break;
                    }

                    if (tipo == 1) {
                        System.out.print("Limite: ");
                        double limite;
                        try {
                            limite = Double.parseDouble(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println(VERMELHO + "Valor de limite inválido!" + RESET);
                            break;
                        }
                        banco.adicionarConta(new ContaCorrente(numero, titular, limite));
                    } else if (tipo == 2) {
                        banco.adicionarConta(new ContaPoupanca(numero, titular));
                    } else {
                        System.out.println(VERMELHO + "Opção de tipo inválida!" + RESET);
                        break;
                    }
                    System.out.println(VERDE + "✅ Conta criada com sucesso!" + RESET);
                    break;

                case 2:
                    System.out.println(CIANO + "\n--- Depósito ---" + RESET);
                    System.out.print("Número da conta: ");
                    numero = sc.nextLine().trim();
                    ContaBancaria contaDep = banco.buscarConta(numero);
                    if (contaDep != null) {
                        System.out.print("Valor: ");
                        double valor;
                        try {
                            valor = Double.parseDouble(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println(VERMELHO + "Valor inválido!" + RESET);
                            break;
                        }
                        contaDep.depositar(valor);
                    } else {
                        System.out.println(VERMELHO + "Conta não encontrada!" + RESET);
                    }
                    break;

                case 3:
                    System.out.println(CIANO + "\n--- Saque ---" + RESET);
                    System.out.print("Número da conta: ");
                    numero = sc.nextLine().trim();
                    ContaBancaria contaSaq = banco.buscarConta(numero);
                    if (contaSaq != null) {
                        System.out.print("Valor: ");
                        double valor;
                        try {
                            valor = Double.parseDouble(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println(VERMELHO + "Valor inválido!" + RESET);
                            break;
                        }
                        contaSaq.sacar(valor);
                    } else {
                        System.out.println(VERMELHO + "Conta não encontrada!" + RESET);
                    }
                    break;

                case 4:
                    System.out.println(CIANO + "\n--- Lista de Contas ---" + RESET);
                    if (banco.listarContas().isEmpty()) {
                        System.out.println(AMARELO + "Nenhuma conta cadastrada." + RESET);
                    } else {
                        for (ContaBancaria c : banco.listarContas()) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 5:
                    System.out.println(CIANO + "\n--- Consultar Saldo ---" + RESET);
                    System.out.print("Número da conta: ");
                    numero = sc.nextLine().trim();
                    ContaBancaria contaSaldo = banco.buscarConta(numero);
                    if (contaSaldo != null) {
                        System.out.println(VERDE + "Saldo: R$ " + contaSaldo.consultarSaldo() + RESET);
                    } else {
                        System.out.println(VERMELHO + "Conta não encontrada!" + RESET);
                    }
                    break;

                case 6:
                    System.out.println(VERDE + "Saindo... Obrigado por usar nosso banco!" + RESET);
                    break;

                default:
                    System.out.println(VERMELHO + "Opção inválida!" + RESET);
            }
        }

        sc.close();
    }
}