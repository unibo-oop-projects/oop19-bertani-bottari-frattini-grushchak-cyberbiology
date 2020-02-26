package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JPanel;

import date.DataProgram;
import utilities.Pair;

/* TO DO:
 *      dimensione frame basata su dimensione schermo
 */

public class ViewWorld extends JFrame {
    private static final long serialVersionUID = 1L;
    private final Map<JPanel, Pair<Integer, Integer>> buttons = new HashMap<>();
    private final int size = (int) Math.sqrt(DataProgram.getNumCellMax());

    public ViewWorld() {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(size * 10, size * 10);

        JPanel panel = new JPanel(new GridLayout(size, size));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                final JPanel square = new JPanel();
                this.buttons.put(square, new Pair<>(x, y));
                square.setBackground(Color.GRAY);
                panel.add(square);
            }
        }
        /*
         * oppure mondo.foreach {...} DA PENSARE*/
        this.setVisible(true);
    }

    public void updateStatus() {
        /*per ogni elemento del mondo applicare il color filter all'elemento*/
    }
}
