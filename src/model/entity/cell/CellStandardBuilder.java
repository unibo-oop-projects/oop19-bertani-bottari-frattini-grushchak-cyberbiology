package model.entity.cell;

import java.util.List;

import model.direction.DirectionEnum;
import model.entity.cell.fields.ActionsManipulation;


public interface CellStandardBuilder {
    CellStandardImpl build();

    CellStandardBuilderImpl  setDirection(DirectionEnum direction);

    CellStandardBuilderImpl setEnergy(int energy);

    CellStandardBuilderImpl  setMineral(int mineral);

    CellStandardBuilderImpl setGenome(List<Integer> genome);

    CellStandardBuilderImpl  setActions(ActionsManipulation actions);

    CellStandardBuilderImpl  setCellTypeName(CellTypeNameEnum cellTypeName);

}
