package model.entity.cell.standard.prefabCell;

import java.util.List;
import java.util.Random;

import model.direction.DirectionDecryptor;
import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.CellStandardBuilder;
import model.entity.cell.standard.CellStandardBuilderImpl;
import model.entity.cell.standard.action.ActionsImpl;
import model.entity.cell.standard.action.ActionsManipulation;
import model.entity.cell.standard.genome.CircularLinkedList;
import model.genome.factory.GenesEnum;
import model.properties.cells.CellData;

public class CellCreatorImpl implements CellCreator {

    private CellStandardBuilder firstCell;
    private final Random rand = new Random();
    private final List<Integer> list = new CircularLinkedList<Integer>();

    @Override
    public final CellStandard build(final int x, final int y, final CellData cellData) {
        firstCell = new CellStandardBuilderImpl(cellData);
        return firstCell.setMineral(0).setX(x).setY(y).setEnergy(cellData.getMaxEnergy()).setMineral(0)
                .setActions(createAction(cellData))
                .setDirection(DirectionDecryptor.getDirection(Math.abs(rand.nextInt())))
                .setGenome(createGenoma(cellData)).build();
    }

    private ActionsManipulation createAction(final CellData cellData) {
        return new ActionsImpl((cellData.getGenesTable().getGene(GenesEnum.DEATH)),
                (cellData.getGenesTable().getGene(GenesEnum.REPRODUCTION)),
                (cellData.getGenesTable().getGene(GenesEnum.MINERALS_ABSORPTION)));
    }

    private List<Integer> createGenoma(final CellData cellData) {
        for (int i = 0; i < cellData.getGenomeSize(); i++) {
            this.list.add(cellData.getGeneDecryptor()
                    .getIndexOfGene(cellData.getGenesTable().getGene(GenesEnum.PHOTOSYNTHESIS)));
        }
        return this.list;
    }
}
