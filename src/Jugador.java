import java.util.Random;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Jugador {
    
    // Se establecen las constantes que usaremos
    private final int TOTAL_CARTAS = 10;
    private final int SEPARACION = 40;
    private final int MARGEN = 10;

    // Se crea un vector llamado cartas. Tiene 10 espacios al ser el total de cartas
    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random(); // Random

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r); // Se instancian las cartas. No puede tener mas cartas que el total.
        }
    }

    // Método para mostrar

    public void mostrar(JPanel pnl) { // El parámetro es el panel en donde se debe mostrar.
        pnl.removeAll(); // Permite remover 
        int posicion = MARGEN; // Se emplea la constante margen
        JLabel[] lblCartas = new JLabel[TOTAL_CARTAS]; // Se usa un vector y su tamaño es del total de cartas
        int z = 0; // El eje Z empieza en 0
        for (Carta carta : cartas) {
            lblCartas[z] = carta.mostrar(pnl, posicion, MARGEN); // Se determinan las coordenadas, guardandolos en un vector
            posicion += SEPARACION; // Se van separando las cartas
            z++; // Va aumentando el eje Z
        }

        z = lblCartas.length - 1; // Se define el valor de Z
        for (JLabel lbl : lblCartas) {
            pnl.setComponentZOrder(lbl, z); //Se va definiendo su posición
            z--; // El orden ira decreciendo, otorgando profundidad.
        }

        pnl.repaint(); // Actualiza en tiempo real el panel
    }

    public String getGrupos() {
        String resultado = "No se encontraron grupos";

        // Se calculan los contadores por nombre de las cartas
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        // Se verifica si hay grupos
        boolean hayGrupos = false;
        for (int contador : contadores) {
            if (contador >= 2) {
                hayGrupos = true;
                break;
            }
        }

        if (hayGrupos) {
            resultado = "Se hallaron los siguientes grupos:\n";
            for (int p = 0; p < contadores.length; p++) {
                int contador = contadores[p];
                if (contador >= 2) {
                    resultado += Grupo.values()[contador] + " de " + NombreCarta.values()[p] + "\n";
                }
            }
        }
        return resultado;
    }

}