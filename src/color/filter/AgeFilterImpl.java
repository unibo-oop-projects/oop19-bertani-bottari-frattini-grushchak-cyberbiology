package color.filter;

import java.awt.Color;
import java.util.Optional;
import java.util.Random;

import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.Cell;
import model.entity.cell.CellTypeNameEnum;
import model.entity.cell.standard.CellStandard;
import model.world.Square;
import model.world.SquareImp;
import model.world.World;
import model.world.WorldImp;
import utilities.Pair;
import date.DataProgram;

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

    private static final int maxAge = data.getMaxAge();
    private float hue = data.getHueColor();

    @Override
    protected Color getCellStandardColor(CellStandard cellstandard) {
        return Color.getHSBColor(hue, 1, brightness(cellstandard.getAge()));
    }

    private float brightness(final int age) {
        return age / maxAge;
    }

}