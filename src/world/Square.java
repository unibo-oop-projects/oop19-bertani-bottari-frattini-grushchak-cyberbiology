package world;

import java.util.Optional;

import model.cell.*;

public interface Square {
    
    /**
     * 
     * @return the terrain of that square
     */
    public Terrain getTerrain ();
    
    /**
     * set minerals and light for that square
     * @param land
     */
    public void setTerrain (int mineral, int light);
    
    /**
     * 
     * @return an optional with the cell if it's present in the square, or null
     */
    public Optional<Entony> getEntony ();
    
    /**
     * create a new cell (dead or alive) in that square
     * @param cell
     */
    public void setEntony(Entony cell);
    
}
