package color.filter;

import java.awt.Color;

import model.entity.cell.standard.CellStandard;

/**
 * Calculates the color of the passed STANDARD_CELL as a parameter based on its age.
 * Starting from a shade chosen by the user, its brightness decreases as the cell ages.
 * LIGHT COLORS -> YOUNG CELLS
 * DARK COLORS -> OLD CELLS
 * 
 */

public class EnergyFilter extends FilterImpl implements Filter {

    private static final int MAX_ENERGY = DATA.getMaxEnergy();
    private float hue = DATA.getHueColor();

    @Override
    protected final Color getCellStandardColor(final CellStandard cellstandard) {
        Color c = Color.getHSBColor(hue, saturation(cellstandard.getEnergy()), 1);
        System.out.print("HUE " + hue);
        System.out.print(" SATURATION " + 1);
        System.out.println(" BRIGHRNESS " +  saturation(cellstandard.getEnergy()));
        return c;
    }

    private float saturation(final int energy) {

        System.out.println("  ->ENERGY " +  energy);
        return energy / MAX_ENERGY;
    }

}