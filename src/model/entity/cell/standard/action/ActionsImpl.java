package model.entity.cell.standard.action;

import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.CellStandardBuilderImpl;
import model.entity.cell.standard.CellStandardImpl;
import model.genome.genes.Gene;
import model.genome.genes.externals.DeathGene;
import model.genome.genes.externals.ReproductionGene;
import model.properties.cells.CellData;

public class ActionsImpl implements ActionsManipulation {
    
    private final DeathGene deathGene;
    private final ReproductionGene reproductionGene;
    
    

    public ActionsImpl(Gene deathGene, Gene reproductionGene) {
        this.deathGene = (DeathGene) deathGene;
        this.reproductionGene = (ReproductionGene) reproductionGene;
    }

    @Override
    public final CellStandard dupicate(final CellStandardImpl cell, CellData cellData) {
        return new CellStandardBuilderImpl(cellData)
                .setDirection(cell.getDirection())
                .setEnergy(cell.getEnergy())
                .setMineral(cell.getMineral())
                .setGenome(cell.getGenome())
                .setActions(cell.getAction())
                .build();
    }

    @Override
    public void reproduce(CellStandard cell) {
        this.reproductionGene.launch(cell);
    }

    @Override
    public void becomeDead(CellStandard cell) {
        System.out.println("i want to die, pls my age");
        this.deathGene.launch(cell);
    }

    @Override
    public ActionsManipulation getAction() {
        return this;
    }
}
