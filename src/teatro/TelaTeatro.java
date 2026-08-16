package teatro;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaTeatro extends JFrame {

    private char[][] teatro = new char[20][20];
    private JButton[][] botoes = new JButton[20][20];
    private double valorIngresso;
    private double valorReserva;

    public TelaTeatro() {
        setTitle("Sistema do Teatro");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                teatro[i][j] = 'L';
            }
        }

        String input = JOptionPane.showInputDialog(null, "Informe o valor do ingresso inteiro (R$):", "80.00");
        if (input == null || input.trim().isEmpty()) {
            System.exit(0);
        }
        valorIngresso = Double.parseDouble(input);
        valorReserva = valorIngresso * 0.40;

        JPanel painelTopo = new JPanel();
        JLabel lblInfo = new JLabel(String.format("Ingresso: R$ %.2f | Reserva (40%%): R$ %.2f", valorIngresso, valorReserva));
        lblInfo.setFont(new Font("Arial", Font.BOLD, 14));
        painelTopo.add(lblInfo);
        add(painelTopo, BorderLayout.NORTH);

        JPanel painelMatriz = new JPanel(new GridLayout(20, 20, 1, 1));
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                botoes[i][j] = new JButton("L");
                botoes[i][j].setFont(new Font("Arial", Font.PLAIN, 9));
                botoes[i][j].setMargin(new Insets(0, 0, 0, 0));
                botoes[i][j].setFocusable(false);
                painelMatriz.add(botoes[i][j]);
            }
        }
        add(painelMatriz, BorderLayout.CENTER);

        JPanel painelMenu = new JPanel(new FlowLayout());

        JButton btnReservar = new JButton("2 - Reservar");
        JButton btnComprar = new JButton("3 - Comprar");
        JButton btnCancelar = new JButton("4 - Cancelar Reserva");
        JButton btnRelatorio = new JButton("5 - Relatório Financeiro");
        JButton btnSair = new JButton("0 - Sair");

        btnReservar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reservarAssentos();
            }
        });

        btnComprar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                comprarAssentos();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cancelarReserva();
            }
        });

        btnRelatorio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                exibirRelatorio();
            }
        });

        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        painelMenu.add(btnReservar);
        painelMenu.add(btnComprar);
        painelMenu.add(btnCancelar);
        painelMenu.add(btnRelatorio);
        painelMenu.add(btnSair);

        add(painelMenu, BorderLayout.SOUTH);
    }

    private void atualizarTabuleiro() {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                botoes[i][j].setText(String.valueOf(teatro[i][j]));
            }
        }
    }

    private void reservarAssentos() {
        String inputQtd = JOptionPane.showInputDialog(this, "Quantos assentos deseja reservar?");
        if (inputQtd == null || inputQtd.trim().isEmpty()) return;

        int qtd = Integer.parseInt(inputQtd);
        for (int k = 0; k < qtd; k++) {
            String inputF = JOptionPane.showInputDialog(this, "Reserva " + (k + 1) + " de " + qtd + "\nInforme a fileira (1-20):");
            if (inputF == null) break;
            String inputC = JOptionPane.showInputDialog(this, "Reserva " + (k + 1) + " de " + qtd + "\nInforme a cadeira (1-20):");
            if (inputC == null) break;

            int fileira = Integer.parseInt(inputF) - 1;
            int cadeira = Integer.parseInt(inputC) - 1;

            if (fileira < 0 || fileira >= 20 || cadeira < 0 || cadeira >= 20) {
                JOptionPane.showMessageDialog(this, "Posição inválida!");
            } else if (teatro[fileira][cadeira] == 'L') {
                teatro[fileira][cadeira] = 'R';
                JOptionPane.showMessageDialog(this, String.format("Reserva realizada com sucesso!\nValor da reserva: R$ %.2f", valorReserva));
            } else {
                JOptionPane.showMessageDialog(this, "Assento indisponível.");
            }
        }
        atualizarTabuleiro();
    }

    private void comprarAssentos() {
        String inputQtd = JOptionPane.showInputDialog(this, "Quantos assentos deseja comprar?");
        if (inputQtd == null || inputQtd.trim().isEmpty()) return;

        int qtd = Integer.parseInt(inputQtd);
        for (int k = 0; k < qtd; k++) {
            String inputF = JOptionPane.showInputDialog(this, "Compra " + (k + 1) + " de " + qtd + "\nInforme a fileira (1-20):");
            if (inputF == null) break;
            String inputC = JOptionPane.showInputDialog(this, "Compra " + (k + 1) + " de " + qtd + "\nInforme a cadeira (1-20):");
            if (inputC == null) break;

            int fileira = Integer.parseInt(inputF) - 1;
            int cadeira = Integer.parseInt(inputC) - 1;

            if (fileira < 0 || fileira >= 20 || cadeira < 0 || cadeira >= 20) {
                JOptionPane.showMessageDialog(this, "Posição inválida!");
            } else if (teatro[fileira][cadeira] == 'L') {
                teatro[fileira][cadeira] = 'V';
                JOptionPane.showMessageDialog(this, String.format("Compra realizada com sucesso!\nValor pago: R$ %.2f", valorIngresso));
            } else {
                JOptionPane.showMessageDialog(this, "Assento indisponível.");
            }
        }
        atualizarTabuleiro();
    }

    private void cancelarReserva() {
        String inputF = JOptionPane.showInputDialog(this, "Informe a fileira (1-20):");
        if (inputF == null) return;
        String inputC = JOptionPane.showInputDialog(this, "Informe a cadeira (1-20):");
        if (inputC == null) return;

        int fileira = Integer.parseInt(inputF) - 1;
        int cadeira = Integer.parseInt(inputC) - 1;

        if (fileira < 0 || fileira >= 20 || cadeira < 0 || cadeira >= 20) {
            JOptionPane.showMessageDialog(this, "Posição inválida!");
        } else if (teatro[fileira][cadeira] == 'R') {
            teatro[fileira][cadeira] = 'L';
            JOptionPane.showMessageDialog(this, "Reserva cancelada com sucesso.");
        } else {
            JOptionPane.showMessageDialog(this, "Este assento não possui reserva.");
        }
        atualizarTabuleiro();
    }

    private void exibirRelatorio() {
        int livres = 0, reservados = 0, vendidos = 0;

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (teatro[i][j] == 'L') livres++;
                else if (teatro[i][j] == 'R') reservados++;
                else if (teatro[i][j] == 'V') vendidos++;
            }
        }

        double totalReservas = reservados * valorReserva;
        double totalVendas = vendidos * valorIngresso;
        double arrecadacaoTotal = totalReservas + totalVendas;

        String relatorio = "=== RELATÓRIO FINANCEIRO ===\n\n" +
                "Assentos livres.......: " + livres + "\n" +
                "Assentos reservados...: " + reservados + "\n" +
                "Assentos vendidos.....: " + vendidos + "\n\n" +
                String.format("Total das reservas....: R$ %.2f\n", totalReservas) +
                String.format("Total das vendas......: R$ %.2f\n", totalVendas) +
                String.format("Arrecadação total.....: R$ %.2f", arrecadacaoTotal);

        JOptionPane.showMessageDialog(this, relatorio, "Relatório Financeiro", JOptionPane.INFORMATION_MESSAGE);
    }
}