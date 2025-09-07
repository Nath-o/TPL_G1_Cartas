
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Carta {

    // El atributo privado indice permite manejar el random
    private int indice;

    // Definimos métodos
    // Se aplica random a la variable r
    public Carta(Random r) {
        indice = r.nextInt(52) + 1; // Va hasta 52, se suma 1 porque 0+1 y 51+1
    }

    // Método para mostrar las cartas
    public JLabel mostrar(JPanel pnl, int x, int y) { // pnl, int son usadas para las coordenadas de las cartas
        String archivoImagen = "imagenes/CARTA" + indice + ".JPG"; // Se obtiene la ruta de la imagen
        ImageIcon imgCarta = new ImageIcon(getClass().getResource(archivoImagen)); // getResource para obtener la carta
        JLabel lblCarta = new JLabel(); // Se instancia el JLabel para mostrar la imagen
        lblCarta.setIcon(imgCarta); // Se asigna la imagen
        // Se usan los X y Y para la ubicación. El resto de dimensiones provienen de los valores de las imagenes.
        lblCarta.setBounds(x, y, imgCarta.getIconWidth(), imgCarta.getIconHeight());

        // Evento al usar el mouse. Es la misma estructura. Esto se activa al hacer click en una carta
        lblCarta.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent me) {
                JOptionPane.showMessageDialog(null, getNombre() + " de " + getPinta());
            }
        });

        pnl.add(lblCarta); // Muestra la carta
        return lblCarta;
    }

    // Se obtiene la pinta y tipo de carta. Se usa el Pinta.java que es de tipo enum
    public Pinta getPinta() {
        if (indice <= 13) {
            return Pinta.TREBOL;
        } else if (indice <= 26) {
            return Pinta.PICA;
        } else if (indice <= 39) {
            return Pinta.CORAZON;
        } else {
            return Pinta.DIAMANTE;
        }
    }

    // Empleando el modulo, podemos conocer el tipo de carta que es.
    public NombreCarta getNombre() {
        int residuo = indice % 13;
        // Si sale un múltiplo de 13 entonces se obtiene el 0. Si sale 0 entonces se usa el nombre en el indice 12.
        // El resto funciona de forma normal.
        int posicion = residuo == 0 ? 12 : residuo - 1;
        return NombreCarta.values()[posicion]; // Se obtiene el nombre de la carta mediante esta linea
    }

}
