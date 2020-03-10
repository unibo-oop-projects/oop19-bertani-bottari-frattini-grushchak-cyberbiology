package color.filter;

import java.awt.Color;
import java.util.Random;

import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.world.Square;
import model.world.World;
import model.world.WorldImp;
import utilities.Pair;
import date.DataProgram;

/**
 * Calculates the color of a given cell based on age.
 * Starting from a shade (VIOLET) it decreases its brightness as the cell ages.
 * LIGHT COLORS -> YOUNG CELLS
 * DARK COLORS -> OLD CELLS
 */
public class AgeFilterImpl implements Filter {

    private int hue = 0;
    private Random rand = new Random();
    private static final DataProgram data = new DataProgram();
    //private static final World w = new WorldImp(data.getWordlHeight(), data.getWordlWidth());

    @Override
    public final Color getColor(Pair<Integer, Integer> pos) {
       /* Entity square = w.getCell(pos.getX(), pos.getY());
        if(!square.getEntity().
                
                
                getEntity().isEmpty() && square.getEntity().....equal(EntityTypeNameEnum.CELL)) {
           /*switch(square.getEntity().get()) {
                case EntityTypeNameEnum.CELL:
                    return Color.getHSBColor(hue, 1, brightness(square.getEntity().get().));
                case EntityTypeNameEnum.STONE:
                    return Color.BLACK;
                default :
                    return Color.LIGHT_GRAY;
            }
            //return Color.LIGHT_GRAY;
        }*/
                    return new Color(rand.nextFloat(), rand.nextFloat(), rand.nextFloat());

    }

    private float brightness(final int age) {
        DataProgram data = new DataProgram();
        int lifeCell =  data.getMaxAge() - age; 
        return lifeCell / data.getMaxAge();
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
