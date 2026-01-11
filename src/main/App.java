package main;

/**
 * Classe principal da aplicação.
 * <p>
 * Contém o método main responsável por iniciar a interface gráfica da aplicação.
 * Utiliza a biblioteca Swing e garante que a interface é criada na thread correta.
 * </p>
 */
public class App {

    /**
     * Método principal da aplicação.
     * <p>
     * Inicia a aplicação gráfica através da thread de eventos do Swing.
     * </p>
     *
     * @param args Argumentos da linha de comandos (não utilizados)
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
