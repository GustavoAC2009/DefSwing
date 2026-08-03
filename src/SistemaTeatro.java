import java.util.Scanner;

public class SistemaTeatro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[][] matriz = new char[20][20];
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                matriz[i][j] = '[';
            }
        }

        System.out.print("Informe o valor do ingresso inteiro (R$): ");
        double valorIngresso = scanner.nextDouble();
        double valorReserva = valorIngresso * 0.40;

        int opcao = -1;

        do {
            System.out.println("\n===========================");
            System.out.println("          TEATRO           ");
            System.out.println("===========================");
            System.out.println("1 - Visualizar teatro");
            System.out.println("2 - Reservar assento(s)");
            System.out.println("3 - Comprar assento(s)");
            System.out.println("4 - Cancelar reserva");
            System.out.println("5 - Relatório financeiro");
            System.out.println("0 - Encerrar");
            System.out.println("===========================");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\nMAPA DO TEATRO");
                    System.out.print("     ");
                    for (int j = 1; j <= 20; j++) {
                        System.out.printf("%02d ", j);
                    }
                    System.out.println("\n-------------------------------------------------------------------");

                    for (int i = 0; i < 20; i++) {
                        System.out.printf("%02d | ", i + 1);
                        for (int j = 0; j < 20; j++) {
                            System.out.print(" " + matriz[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.print("Quantos assentos deseja reservar? ");
                    int qtdReservas = scanner.nextInt();

                    for (int k = 1; k <= qtdReservas; k++) {
                        System.out.print("Fileira (1 a 20): ");
                        int fileira = scanner.nextInt() - 1;
                        System.out.print("Cadeira (1 a 20): ");
                        int cadeira = scanner.nextInt() - 1;

                        if (fileira >= 0 && fileira < 20 && cadeira >= 0 && cadeira < 20) {
                            if (matriz[fileira][cadeira] == 'L') {
                                matriz[fileira][cadeira] = 'R';
                                System.out.printf("Reserva realizada com sucesso! Valor: R$ %.2f\n", valorReserva);
                            } else {
                                System.out.println("Assento indisponível.");
                            }
                        } else {
                            System.out.println("Posição inválida.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Quantos assentos deseja comprar? ");
                    int qtdCompras = scanner.nextInt();

                    for (int k = 1; k <= qtdCompras; k++) {
                        System.out.print("Fileira (1 a 20): ");
                        int fileira = scanner.nextInt() - 1;
                        System.out.print("Cadeira (1 a 20): ");
                        int cadeira = scanner.nextInt() - 1;

                        if (fileira >= 0 && fileira < 20 && cadeira >= 0 && cadeira < 20) {
                            if (matriz[fileira][cadeira] == 'L') {
                                matriz[fileira][cadeira] = 'V';
                                System.out.printf("Compra realizada com sucesso! Valor pago: R$ %.2f\n", valorIngresso);
                            } else if (matriz[fileira][cadeira] == 'R') {
                                System.out.print("Assento reservado. Deseja converter em compra? (1-Sim / 2-Não): ");
                                int resposta = scanner.nextInt();
                                if (resposta == 1) {
                                    matriz[fileira][cadeira] = 'V';
                                    System.out.printf("Convertido com sucesso! Valor complementar: R$ %.2f\n", (valorIngresso - valorReserva));
                                }
                            } else {
                                System.out.println("Assento indisponível.");
                            }
                        } else {
                            System.out.println("Posição inválida.");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Fileira (1 a 20): ");
                    int fCanc = scanner.nextInt() - 1;
                    System.out.print("Cadeira (1 a 20): ");
                    int cCanc = scanner.nextInt() - 1;

                    if (fCanc >= 0 && fCanc < 20 && cCanc >= 0 && cCanc < 20) {
                        if (matriz[fCanc][cCanc] == 'R') {
                            matriz[fCanc][cCanc] = 'L';
                            System.out.println("Reserva cancelada com sucesso!");
                        } else {
                            System.out.println("Este assento não possui reserva.");
                        }
                    } else {
                        System.out.println("Posição inválida.");
                    }
                    break;

                case 5:
                    int livres = 0, reservados = 0, vendidos = 0;

                    for (int i = 0; i < 20; i++) {
                        for (int j = 0; j < 20; j++) {
                            if (matriz[i][j] == 'L') livres++;
                            else if (matriz[i][j] == 'R') reservados++;
                            else if (matriz[i][j] == 'V') vendidos++;
                        }
                    }

                    double totalReservas = reservados * valorReserva;
                    double totalVendas = vendidos * valorIngresso;

                    System.out.println("\n=== RELATÓRIO FINANCEIRO ===");
                    System.out.println("Assentos livres.......: " + livres);
                    System.out.println("Assentos reservados...: " + reservados);
                    System.out.println("Assentos vendidos.....: " + vendidos);
                    System.out.printf("Total das reservas....: R$ %.2f\n", totalReservas);
                    System.out.printf("Total das vendas......: R$ %.2f\n", totalVendas);
                    System.out.printf("Arrecadação total.....: R$ %.2f\n", (totalReservas + totalVendas));
                    break;

                case 0:
                    System.out.println("\nEncerrando o sistema...");
                    break;

                default:
                    System.out.println("\nOpção inválida!");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }
}