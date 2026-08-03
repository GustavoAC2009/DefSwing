package jogo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaJogoVelha extends JFrame {

    private JButton[][] botoes = new JButton[3][3];
    private JLabel lblStatus;
    private String jogadorAtual = "X";
    private boolean jogoAtivo = true;
    private int jogadas = 0;

    public TelaJogoVelha() {
        setTitle("Jogo da Velha");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(5, 5));

        lblStatus = new JLabel("Vez do jogador: " + jogadorAtual, SwingConstants.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblStatus, BorderLayout.NORTH);

        JPanel painelTabuleiro = new JPanel(new GridLayout(3, 3, 5, 5));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botoes[i][j] = new JButton("");
                botoes[i][j].setFont(new Font("Arial", Font.BOLD, 32));
                botoes[i][j].setFocusable(false);

                final JButton btn = botoes[i][j];
                btn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (jogoAtivo && btn.getText().isEmpty()) {
                            btn.setText(jogadorAtual);
                            btn.setEnabled(false);
                            jogadas++;

                            if (verificarVencedor()) {
                                lblStatus.setText("Jogador " + jogadorAtual + " venceu!");
                                JOptionPane.showMessageDialog(null, "Parabéns!\nJogador " + jogadorAtual + " venceu!");
                                jogoAtivo = false;
                            } else if (jogadas == 9) {
                                lblStatus.setText("Empate!");
                                JOptionPane.showMessageDialog(null, "Empate!\nNenhum jogador venceu.");
                                jogoAtivo = false;
                            } else {
                                if (jogadorAtual.equals("X")) {
                                    jogadorAtual = "O";
                                } else {
                                    jogadorAtual = "X";
                                }
                                lblStatus.setText("Vez do jogador: " + jogadorAtual);
                            }
                        }
                    }
                });

                painelTabuleiro.add(btn);
            }
        }
        add(painelTabuleiro, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();
        JButton btnNovo = new JButton("Novo Jogo");
        JButton btnSair = new JButton("Sair");

        btnNovo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                jogadorAtual = "X";
                jogoAtivo = true;
                jogadas = 0;
                lblStatus.setText("Vez do jogador: " + jogadorAtual);

                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        botoes[i][j].setText("");
                        botoes[i][j].setEnabled(true);
                    }
                }
            }
        });

        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSair);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    private boolean verificarVencedor() {
        for (int i = 0; i < 3; i++) {
            if (checar(botoes[i][0], botoes[i][1], botoes[i][2])) return true;
            if (checar(botoes[0][i], botoes[1][i], botoes[2][i])) return true;
        }
        if (checar(botoes[0][0], botoes[1][1], botoes[2][2])) return true;
        if (checar(botoes[0][2], botoes[1][1], botoes[2][0])) return true;

        return false;
    }

    private boolean checar(JButton b1, JButton b2, JButton b3) {
        String texto = b1.getText();
        return !texto.isEmpty() && texto.equals(b2.getText()) && texto.equals(b3.getText());
    }
}