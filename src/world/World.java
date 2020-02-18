package world;

import java.awt.Dimension;
import java.awt.Toolkit;

import utils.Pair;

/**
 * 
 * a class that creates the world where the cells lives
 *
 */


public class World {
    private Dimension size;
    
    public void create () {
        size=Toolkit.getDefaultToolkit().getScreenSize();
        double height=size.getHeight();
        double width=size.getWidth();
        
        
    }
    
    
    
    
}
