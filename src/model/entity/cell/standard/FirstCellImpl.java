package model.entity.cell.standard;

import java.util.Random;

import model.direction.DirectionDecryptor;
import model.entity.cell.standard.action.ActionsImpl;
import model.properties.cells.CellData;

public class FirstCellImpl implements FirstCell {

    @Override
    public CellStandard build(int x, int y, CellData cellData) {
        
        CellStandardBuilder firstCell = new CellStandardBuilderImpl();
        Random rand = new Random();
        
        return firstCell.setMineral(0)
                .setEnergy(cellData.getMaxEnergy())
                .setMineral(0)
                .setActions(new ActionsImpl())
                .setDirection(DirectionDecryptor.getDirection(Math.abs(rand.nextInt())))
                .setCellData(cellData)
                .build();
    }

}
