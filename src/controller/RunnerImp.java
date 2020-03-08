package controller;
import java.util.HashMap;
import java.util.Map;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.AbstractCell;
import model.entity.cell.Cell;
import model.entity.cell.CellTypeNameEnum;
import model.world.GravityImp;
import model.world.WorldImp;

public class RunnerImp implements Runner {

    

    @Override
    public void aliveCells(WorldImp screen) {  
        screen
        .getMap()
        .keySet()
        .stream()
        .filter(p -> screen.getType(p.getX(), p.getY()) == EntityTypeNameEnum.CELL)
        .filter(p -> screen.getCellType(p.getX(), p.getY()) == CellTypeNameEnum.CELL_STANDARD_ALIVE)
        .forEach(p -> screen.getEntity(p.getX(), p.getY()));
        
    }

    @Override
    public void deadCells(WorldImp screen) {
        GravityImp gravity = new GravityImp();
        screen
        .getMap()
        .keySet()
        .stream()
        .filter(p -> screen.getType(p.getX(), p.getY()) == EntityTypeNameEnum.CELL)
        .filter(p -> screen.getCellType(p.getX(), p.getY()) == CellTypeNameEnum.CELL_DEAD)
        .forEach(p -> gravity.cellFallingDown(p.getX(), p.getY()));
    }

}
