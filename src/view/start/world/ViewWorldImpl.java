package view.start.world;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

import color.filter.AgeFilterImpl;
import color.filter.Filter;
import date.DataProgram;
import utilities.DimensionComponent;
import utilities.Pair;
import view.menu.data.setting.AddElem;


public class ViewWorldImpl extends JPanel implements ViewWorld, AddElem<JPanel, Integer> {
    private static final long serialVersionUID = 1L;
    private final Map<JPanel, Pair<Integer, Integer>> squares = new HashMap<>();
    private final DataProgram data = new DataProgram();
    private int countUpDate = 0;
    private final int width = data.getWordlWidth();
    private final int height =  data.getWordlHeight();
    private final int sizeSquare = Math.min(DimensionComponent.WORLD_FRAME.getDimension().height / height,
            DimensionComponent.WORLD_FRAME.getDimension().width / width);
    private final Dimension size = new Dimension(sizeSquare * width, sizeSquare * height);

    public ViewWorldImpl() {
        this.add(grid());
        this.setPreferredSize(size);
    }

    @Override
    public final JPanel getElem() {
        return this;
    }

    @Override
    public final Integer getValue() {
        return null;
    }

    @Override
    public final void updateStatus() {
        Filter filter = setectFilter();
        countUpDate++;
        squares.forEach((sq, pos) -> sq.setBackground(filter.getColor(pos)));
    }

    public final int getCoutUpDate() {
        return countUpDate;
    }

    private Filter setectFilter() {
        Filter filter;
        switch (data.getColorFilter()) {
            case AGE: filter = new AgeFilterImpl();
            case ENERGY: System.out.println("ENERGY");//throw new IllegalStateException("CLASSE NON ANCORA IMPLEMENTATA");
            case NUTRITION:  System.out.println("NUTRITION");//throw new IllegalStateException("CLASSE NON ANCORA IMPLEMENTATA");
            default: filter = new AgeFilterImpl();
        }
        return filter;
    }

    private JPanel getSquare() {
        JPanel square = new JPanel();
        square.setSize(new Dimension(sizeSquare, sizeSquare));
        square.setBackground(Color.LIGHT_GRAY);
        return square;
    }

    private JPanel grid() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(height, width));
        panel.setPreferredSize(size);
        panel.setBorder(new EtchedBorder(EtchedBorder.RAISED));
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                final JPanel square = getSquare();
                squares.put(square, new Pair<>(x, y));
                if (x==2 && y == 10 || x ==9 && y ==5) {
                    square.setBackground(Color.BLACK);
                }
                panel.add(square);
            }
        }
        return panel;
    }

}
