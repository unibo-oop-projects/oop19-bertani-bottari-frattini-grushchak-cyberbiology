package model.entity.cell.standard;

import java.util.List;

import model.direction.Direction;
import model.direction.DirectionEnum;
import model.entity.cell.CellTypeNameEnum;
import model.entity.cell.standard.action.ActionsManipulation;


public interface CellStandardBuilder {
    CellStandard build();

    CellStandardBuilderImpl  setDirection(Direction direction);

    CellStandardBuilderImpl setEnergy(int energy);

    CellStandardBuilderImpl  setMineral(int mineral);

    CellStandardBuilderImpl setGenome(List<Integer> genome);

    CellStandardBuilderImpl  setActions(ActionsManipulation actions);

    CellStandardBuilderImpl  setCellTypeName(CellTypeNameEnum cellTypeName);

}
