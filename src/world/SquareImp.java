package world;

import java.util.Optional;

public class SquareImp implements Square {
    
    private Terrain terrain=new Terrain();
    protected Optional<Entony> cell;

    @Override
    public Terrain getTerrain() {
        return this.terrain;
    }

    @Override
    public void setTerrain(int light, int mineral) {
        this.terrain.mineral=mineral;
        this.terrain.light=light;
        
    }

    @Override
    public Optional<Entony> getEntony() {
        return Optional.ofNullable(cell);
    }

    @Override
    public void setEntony(Entony cell) {
        this.cell=cell;
        
    }

}
