package view.start.world;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.EtchedBorder;

import color.filter.AgeFilterImpl;
import color.filter.Filter;
import date.DataProgram;
import utilities.DimensionComponent;
import utilities.Pair;
import view.menu.data.setting.AddElem;


public class ViewWorldImpl extends JPanel implements ViewWorld{
    private static final long serialVersionUID = 1L;
    private final Map<JPanel, Pair<Integer, Integer>> squares = new HashMap<>();
    private final DataProgram data = new DataProgram();
    private final int width = data.getWordlWidth();
    private final int height =  data.getWordlHeight();
    private final int sizeSquare = Math.min(DimensionComponent.WORLD_FRAME.getDimension().height/height,
            DimensionComponent.WORLD_FRAME.getDimension().width/width);
    private final Dimension size = new Dimension(sizeSquare * width, sizeSquare * height);

    public ViewWorldImpl() {
        this.setLayout(new GridLayout(height, width));
        this.setSize(size);
        this.setBorder(new EtchedBorder(EtchedBorder.RAISED));
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                final JPanel square = getSquare();
                squares.put(square, new Pair<>(x, y));
                this.add(square);
            }
        }
    }

    @Override
    public final JPanel getElem() {
        return this;
    }

    @Override
    public final Integer getValue() {
        return 0;
    }

    @Override
    public final void updateStatus() {
        Filter filter;
        switch (data.getColorFilter()) {
            case AGE: filter = new AgeFilterImpl();
            case ENERGY: throw new IllegalStateException("CLASSE NON ANCORA IMPLEMENTATA");
            case NUTRITION: throw new IllegalStateException("CLASSE NON ANCORA IMPLEMENTATA");
            default: filter = new AgeFilterImpl();
        }
        squares.forEach((sq, pos) -> sq.setBackground(filter.getColor(pos)));
    }

    private JPanel getGrid() {
        JPanel panel = new JPanel(new GridLayout(height, width));
        panel.setSize(size);
        Border etchedBorder = new EtchedBorder(EtchedBorder.RAISED);
        panel.setBorder(etchedBorder);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                final JPanel square = getSquare();
                squares.put(square, new Pair<>(x, y));
                panel.add(square);
            }
        }
        return panel;
    }

    private JPanel getSquare() {
        JPanel square = new JPanel();
        square.setSize(new Dimension(sizeSquare, sizeSquare));
        square.setBackground(Color.LIGHT_GRAY);
        return square;
    }
}
