package color.filter;

import java.awt.Color;
import model.entity.cell.standard.CellStandard;

/**
 * Calculates the color of a standard cell according to its age,
 * the hue is set by default or by the user.
 * 
 */
public class AgeFilter extends FilterImpl implements Filter {

    private static final int MAX_AGE = DATA.getMaxAge();
    private float hue = DATA.getHueColor();

    /**
     * Calculates the color of the passed STANDARD_CELL as a parameter based on its age.
     * Starting from a shade chosen by the user, its brightness decreases as the cell ages.
     * LIGHT COLORS -> YOUNG CELLS
     * DARK COLORS -> OLD CELLS
     * @param cellstandard standard cell of which you want to know the color
     * @return cell color 
     */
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
