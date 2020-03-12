package model.entity.cell.standard;

import java.util.List;

import model.direction.Direction;
import model.entity.cell.standard.action.ActionsManipulation;
import model.properties.cells.CellData;


public interface CellStandardBuilder {
    CellStandard build();

    CellStandardBuilder setDirection(Direction direction);

    CellStandardBuilder setEnergy(int energy);

    CellStandardBuilder setMineral(int mineral);
    
    CellStandardBuilder setCellData(CellData cellData);

    CellStandardBuilder setGenome(List<Integer> genome);

    CellStandardBuilder setActions(ActionsManipulation actions);

}
