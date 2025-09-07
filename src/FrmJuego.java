
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.WindowConstants;

public class FrmJuego extends JFrame {

    private JPanel pnlJugador1, pnlJugador2; // Se hacen globales los paneles de los jugadores al ser necesario
    private Jugador jugador1, jugador2; // Se crean los objetos jugador para usar Jugador.java
    JTabbedPane tpJugadores; // Permite manejar las pestañas

    // Método constructor
    public FrmJuego() {

        // Interfaz de cartas
        setSize(600, 300);
        setTitle("Juego de Cartas");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        // Colocar la ventana en el centro
        setLayout(null);

        // Sección para el botón de repartir
        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        getContentPane().add(btnRepartir);
        // Sección para el botón de verificar
        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        getContentPane().add(btnVerificar);

        // Para crear pestañas se usa la clase JPanel. Cada pestaña tiene su propia interfaz y permite un HUD mas limpio
        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(50, 255, 0)); // Se crea el diseño del panel del jugador 1
        pnlJugador1.setLayout(null); // Se otorga un layout para que el sistema de coordenadas funcione correctamente.
        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 255, 255)); // Se crea el diseño del panel del jugador 2
        pnlJugador2.setLayout(null); // Se otorga un layout para que el sistema de coordenadas funcione correctamente.

        tpJugadores = new JTabbedPane();
        tpJugadores.addTab("Jugador 1", pnlJugador1); // Titulo del panel 1
        tpJugadores.addTab("Jugador 2", pnlJugador2); // Título del panel 2
        tpJugadores.setBounds(10, 40, 550, 200); // Tamaño de la seccion de paneles
        getContentPane().add(tpJugadores);

        // Agregar los eventos
        btnRepartir.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                repartir();
            }

        });
        // Se agrega el segundo evento
        btnVerificar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                verificar();
            }

        });

        // Se crean las instancias para el correcto funcionamiento del programa
        jugador1 = new Jugador();
        jugador2 = new Jugador();

    }

    // Se crea la funcionalidad por fuera
    private void repartir() {
        jugador1.repartir(); // Se reparten las cartas al panel del jugador 1
        jugador2.repartir(); // Se reparten las cartas al panel del jugador 2

        jugador1.mostrar(pnlJugador1); // Se muestran las cartas en el panel correspondiente
        jugador2.mostrar(pnlJugador2);
    }

    // Se crea la segunda funcionalidad
    private void verificar() {
        switch (tpJugadores.getSelectedIndex()) {
            case 0:
                JOptionPane.showMessageDialog(null, jugador1.getGrupos());
                break;
            case 1:
                JOptionPane.showMessageDialog(null, jugador2.getGrupos());
                break;
        }
    }

}
