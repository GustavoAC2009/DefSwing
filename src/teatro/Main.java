package teatro;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                TelaTeatro tela = new TelaTeatro();
                tela.setVisible(true);
            }
        });
    }
}