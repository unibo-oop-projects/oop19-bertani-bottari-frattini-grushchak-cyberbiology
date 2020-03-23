package view.start.world;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

import color.filter.AgeFilter;
import color.filter.ColorProgram;
import color.filter.EnergyFilter;
import color.filter.Filter;
import color.filter.Filters;
import color.filter.NutritionFilter;
import data.DataProgramImpl;
import model.world.World;
import utilities.DimensionComponent;
import utilities.Pair;
import view.menu.data.setting.AddElem;

/**
 * Class that implements a panel in which is enclosed the interface of the world consisting of squares 
 * arranged close together as many as set by the user.
 *
 */
public class ViewWorldImpl extends JPanel implements UpdateWorld, AddElem {
    private static final long serialVersionUID = 1L;
    private final Map<JPanel, Pair<Integer, Integer>> squares = new HashMap<>();
    private final DataProgramImpl data = new DataProgramImpl();
    private int countUpDate = 0;
    private final int width = data.getWorldWidth();
    private final int height =  data.getWorldHeight();
    private final int sizeSquare = Math.min(DimensionComponent.WORLD_FRAME.getDimension().height / height,
            DimensionComponent.WORLD_FRAME.getDimension().width / width);
    private final Dimension size = new Dimension(sizeSquare * width, sizeSquare * height);
    private World world;
    private Filter filter = null;
    private Filter temfilter = null;

    public ViewWorldImpl(final World world) {
        this.world = world;
        this.add(grid());
        this.setPreferredSize(size);
    }

    @Override
    public final JPanel getElem() {
        return this;
    }

    @Override
    public final void updateStatus() {
        countUpDate++;
        if (filter == null) {
            setectFilter(data.getColorFilter());
        }
        if (filter != temfilter) {
            filter = temfilter;
        }
        squares.forEach((sq, pos) -> sq.setBackground(filter.getColor(world.getSquare(pos.getX(), pos.getY()).getEntity())));
    }

    @Override
    public final int getCellAlive() {
        return world.getAliveCells();
    }

    @Override
    public final int getCellDeath() {
        return world.getDeadCells();
    }

    @Override
    public final int getCoutUpDate() {
        return countUpDate;
    }
    
    @Override
    public void updateFilter(final String name) {
        setectFilter(Filters.getEnum(name));
    }

    private void setectFilter(final Filters filt) {
        switch (filt) {
            case AGE: temfilter = new AgeFilter(); break;
            case ENERGY: temfilter = new EnergyFilter(); break;
            case NUTRITION: temfilter = new NutritionFilter(); break;
            default: throw new IllegalStateException("ENUM NON ESISTENTE");
        }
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
                square.setBackground(ColorProgram.BACKGROUND_COLOR.getColor());
                panel.add(square);
            }
        }
        return panel;
    }
}
