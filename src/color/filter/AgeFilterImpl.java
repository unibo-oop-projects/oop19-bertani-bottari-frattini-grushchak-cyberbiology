package color.filter;

import java.awt.Color;

import model.entity.cell.standard.CellStandard;

/**
 * Calculate the color of a given square by calculating the color of cells according to age.
 * STANDARD_CELL
 * Starting from a shade chosen by the user decreases its brightness as the cell ages.
 * LIGHT COLORS -> YOUNG CELLS
 * DARK COLORS -> OLD CELLS
 * 
 * _CELL_DEATH_
 * LightGrey default color
 *
 * _STONE_
 * DarkGray color 
 */

public class AgeFilterImpl extends FilterImpl implements Filter {

    private static final int MAX_AGE = DATA.getMaxAge();
    private float hue = DATA.getHueColor();

    @Override
    protected final Color getCellStandardColor(final CellStandard cellstandard) {
        Color c = Color.getHSBColor(hue, 1, brightness(cellstandard.getAge()));
        System.out.print("HUE " + hue);
        System.out.print(" SATURATION " + 1);
        System.out.println(" BRIGHRNESS " +  brightness(cellstandard.getAge()));
        return c;
    }

    private float brightness(final int age) {
        System.out.println("  ->AGE " +  age);
        return age / MAX_AGE;
    }

}
