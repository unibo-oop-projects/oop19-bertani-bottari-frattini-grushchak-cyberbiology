package model.entity.cell;

import model.entity.cell.fields.ActionsManipulation;

public class ActionsImpl implements ActionsManipulation {

    @Override
    public void becomeDead() {
        // TODO Auto-generated method stub

    }

    @Override
    public final CellStandardImpl dupicate(final CellStandardImpl cell) {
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
