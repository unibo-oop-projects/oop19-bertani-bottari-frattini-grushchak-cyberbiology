package color.filter;

import java.awt.Color;

import model.entity.cell.standard.CellStandard;

/**
 * Calculates the color of a standard cell according to its age,
 * the hue is set by default or by the user.
 * 
 */
public class EnergyFilter extends FilterImpl implements Filter {

    private static final int MAX_ENERGY = DATA.getMaxEnergy();
    private float hue = DATA.getHueColor();

    /**
     * Calculates the color of the STANDARD_CELL passed as a parameter based on its energy.
     * Starting from a shade chosen by the user, its saturation decreases as the energy decreases.
     * BRIGHT COLORS-> HIGHER ENERGY
     * OFF COLORS-> LESS ENERGY
     * @param cellstandard standard cell of which you want to know the color
     * @return cell color 
     */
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
        return (float) energy / MAX_ENERGY;
    }

}
