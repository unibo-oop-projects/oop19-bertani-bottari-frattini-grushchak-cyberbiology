package controller;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellTypeNameEnum;
import model.world.GravityImp;
import model.world.World;

public class RunnerImp implements Runner {

    @Override
    public final void aliveCells(final World screen) {
        screen
        .getMap()
        .keySet()
        .stream()
        .filter(p -> screen.isThereAnything(p.getX(), p.getY()))
        .filter(p -> screen.getType(p.getX(), p.getY()).equals(EntityTypeNameEnum.CELL))
        .filter(p -> screen.getCellType(p.getX(), p.getY()).equals(CellTypeNameEnum.CELL_STANDARD_ALIVE))
        .forEach(p -> screen.getSquare(p.getX(), p.getY()).getCell().run());
    }

    @Override
    public final void deadCells(final World screen) {
        GravityImp gravity = new GravityImp();
        screen
        .getMap()
        .keySet()
        .stream()
        .filter(p -> screen.isThereAnything(p.getX(), p.getY()))
        .filter(p -> screen.getType(p.getX(), p.getY()).equals(EntityTypeNameEnum.CELL))
        .filter(p -> screen.getCellType(p.getX(), p.getY()).equals(CellTypeNameEnum.CELL_DEAD))
        .forEach(p -> gravity.cellFallingDown(screen, p.getX(), p.getY()));
    }

}
