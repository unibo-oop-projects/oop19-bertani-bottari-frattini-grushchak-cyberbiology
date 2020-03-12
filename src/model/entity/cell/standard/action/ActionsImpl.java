package model.entity.cell.standard.action;

import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.CellStandardBuilderImpl;
import model.entity.cell.standard.CellStandardImpl;

public class ActionsImpl implements ActionsManipulation {

    @Override
    public void becomeDead() {
        // TODO Auto-generated method stub
    }

    @Override
    public final CellStandard dupicate(final CellStandardImpl cell) {
        return new CellStandardBuilderImpl()
                .setDirection(cell.getDirection())
                .setEnergy(cell.getEnergy())
                .setMineral(cell.getMineral())
                .setCellTypeName(cell.getCellTypeName())
                .setGenome(cell.getGenome())
                .build();
    }

    @Override
    public void reproduce() {
        // TODO Auto-generated method stub
    }
}
