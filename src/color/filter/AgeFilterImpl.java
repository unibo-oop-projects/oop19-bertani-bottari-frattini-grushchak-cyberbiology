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
public class AgeFilterImpl implements Filter {

    private static final DataProgram data = new DataProgram();
    private static final int maxAge = data.getMaxAge();
    private float hue = data.getHueColor();

    @Override
    public final Color getColor(Optional<Entity> square) {
        Color color;
       if(square.isEmpty()) {
           color = colorEntity(square.get());
       } else {
           color = Color.LIGHT_GRAY;
       }
        return color;

    }

    private Color colorEntity(Entity entity) {
        Color entityColor;
        switch(entity.getEntityType()) {
            case CELL: entityColor = cellColor((Cell) entity); break;
            case STONE: entityColor = Color.DARK_GRAY; break;
            default: throw new IllegalStateException();         
        }
        return entityColor;
    }

    private Color cellColor(Cell cell) {
        Color cellColor;
        switch(cell.getCellTypeName()) {
            case CELL_STANDARD_ALIVE: 
                CellStandard cellstandard = (CellStandard) cell;
                cellColor = Color.getHSBColor(hue, 1, brightness(cellstandard.getEnergy()));
                break;
            case CELL_DEAD:
                cellColor = Color.LIGHT_GRAY;
                break;
            default: throw new IllegalStateException();
        }
        return cellColor;
    }

    private float brightness(final int age) {
        return age / maxAge;
    }

}

/*private int hueColor = 0;
private final int maxAgeCell = DataProgram.getMaxAge();

@Override
public final Color getColor(final Entony c) {
    if(c.) {
        return Color.LIGHT_GRAY;
    }else {
        return Color.getHSBColor(HUE_COLOR, 100, brightness(c.getAge()));
    }

}

/** 
 * calculates the percentage of life left to the cell.
 * age : maxAge = X : 100
 * @param age
 * @return percentage of cell life
 */
/**/
