package color.filter;

import java.awt.Color;

import model.cell.Cell;
import model.entity.Entity;
import model.world.Square;
import date.DataProgram;

/**
 * Calculates the color of a given cell based on age.
 * Starting from a shade (VIOLET) it decreases its brightness as the cell ages.
 * LIGHT COLORS -> YOUNG CELLS
 * DARK COLORS -> OLD CELLS
 */
public class AgeFilterImpl implements AgeFilter {

    @Override
    public Color getColor(Square square) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setColorForFilter(int c) {
        // TODO Auto-generated method stub
        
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
/*private float brightness(final int age) {
    int lifeCell =  maxAgeCell - age; 
    return lifeCell * 100 / DataProgram.getMaxAge();
}*/
