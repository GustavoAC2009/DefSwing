package jogo;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                TelaJogoVelha tela = new TelaJogoVelha();
                tela.setVisible(true);
            }
        });
    }
}