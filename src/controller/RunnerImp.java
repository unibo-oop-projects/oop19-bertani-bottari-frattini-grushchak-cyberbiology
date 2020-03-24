package controller;
import model.caster.CastClass;
import model.caster.CastClassImp;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellTypeNameEnum;
import model.gravity.GravityImp;
import model.world.World;
import model.world.WorldImp;

public class RunnerImp implements Runner {
    
    private final CastClass cast = new CastClassImp();
    
    private final World screen;
    
    RunnerImp(final WorldImp world) {
        this.screen = world;
    }

    @Override
    public final void aliveCells() {
        screen.getMap().values().stream()
        .map(m -> m.getEntity())
        .filter(f -> f.isPresent())
        .map(m -> m.get())
        .filter(f -> f.getEntityType().equals(EntityTypeNameEnum.CELL))
        .map(m -> cast.cellCast(m))
        .filter(f -> f.getCellTypeName().equals(CellTypeNameEnum.CELL_STANDARD_ALIVE))
        .map(m -> cast.cellStandardCast(m))
        .filter(f -> f.isActive())
        .forEach(c -> c.run());
    }

    @Override
    public final void deadCells() {
        GravityImp gravity = new GravityImp(this.screen);
        screen.getMap().values().stream()
        .map(m -> m.getEntity())
        .filter(f -> f.isPresent())
        .map(m -> m.get())
        .filter(f -> f.getEntityType().equals(EntityTypeNameEnum.CELL))
        .map(m -> cast.cellCast(m))
        .filter(f -> f.getCellTypeName().equals(CellTypeNameEnum.CELL_DEAD))
        .map(m -> cast.cellDeadCast(m))
        .forEach(c -> gravity.cellFallingDown(c));
    }

}
