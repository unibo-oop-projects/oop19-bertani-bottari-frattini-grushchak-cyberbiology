package model.genome.genes.externals;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.direction.DirectionEnum;
import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.prefabCell.CellCreator;
import model.entity.cell.standard.prefabCell.CellCreatorImpl;
import model.genome.decryptor.GeneDecryptor;
import model.genome.decryptor.GeneDecryptorImpl;
import model.genome.factory.GenesEnum;
import model.genome.factory.GenesFactoryImpl;
import model.genome.factory.GenesTableImpl;
import model.properties.cells.CellData;
import model.properties.cells.CellDataBuilderImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.genes.GenesData;
import model.properties.genes.GenesDataBuilderImpl;
import model.world.World;
import model.world.WorldImp;

/**
 * 
 * Test for Externals genes.
 *
 */
public class TestExternalGenes implements CellFamily {
    private World world;
    private CellCreator creator;
    private GeneDecryptor decryptor;

    /**
     * initialization.
     */
    @BeforeEach
    private void reset() {
        final World world = new WorldImp(10, 10);
        this.world = world;
        //create the data needed for creating genes by GenesFactory
        final GenesData genesData = new GenesDataBuilderImpl(world).build();

        //create a gene decryptor needed for creating CellData. 
        final GeneDecryptor decryptor = new GeneDecryptorImpl(
                CellsDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue().intValue(),
                new GenesTableImpl(new GenesFactoryImpl(genesData)));
        this.decryptor = decryptor;
        //create cell data needed for creating a first cell.
        final CellData cellData = new CellDataBuilderImpl(decryptor).build();

        this.creator = new CellCreatorImpl(cellData);
        //initialize world with the first cells.
        //new WorldInitialization(world, new CellCreatorImpl(cellData), DataProgramImpl.getModProg());
    }

    /**
     * Test correct work of {@link CellFamily}.
     */
    @Test
    public final void testCellFamilyControl() {
        final CellStandard cellA = creator.newAllPhotosyntesisCell(0, 0);
        final CellStandard cellB = creator.newAllPhotosyntesisCell(0, 1);

        assertTrue(areRelatives(cellA, cellB));

        for (int i = 0; i <= CellFamily.TOLERANCE; i++) {
            cellB.setGene(i, -1);
        }

        assertFalse(areRelatives(cellA, cellB));
    }

    /**
     * Test correct work of {@link DeathGene}.
     */
    @Test
    public final void testDeathGene() {
        final CellStandard cell = creator.newAllPhotosyntesisCell(1, 1);
        this.world.putCell(cell.getX(), cell.getY(), cell);
        this.decryptor.getGeneOfEnum(GenesEnum.DEATH).launch(cell);
        assertFalse(cell.isActive());
    }

    /**
     * Test correct work of genes that make a cell eats another cell.
     */
    @Test
    public final void testEatingGenes() {
        final CellStandard cellA = creator.newAllPhotosyntesisCell(0, 0);
        this.world.putCell(cellA.getX(), cellA.getY(), cellA);
        final CellStandard cellB = creator.newAllPhotosyntesisCell(1, 0); // cellB is on East of CellA
        this.world.putCell(cellB.getX(), cellB.getY(), cellB);
        //set genes of cellA because it will be use them for determinate direction of attack.
        cellA.setGene(1, DirectionEnum.EAST.getIndex());
        cellA.setGene(2, DirectionEnum.EAST.getIndex());
        //set same genes for cellB for meke it relatives to cellA.
        cellB.setGene(1, DirectionEnum.EAST.getIndex());
        cellB.setGene(2, DirectionEnum.EAST.getIndex());
        cellA.decrementEnergy(100);
        // save current level of energy for.
        final int energy = cellA.getEnergy();

        //lunch the gene that don't attack relatives
        this.decryptor.getGeneOfEnum(GenesEnum.EAT_ALL_EXCEPT_RELATIVES).launch(cellA);
        assertTrue(cellB.isActive());
        assertTrue(this.world.isThereAnything(cellB.getX(), cellB.getY()));

        //lunch the gene that attck all.
        this.decryptor.getGeneOfEnum(GenesEnum.EAT_ALL).launch(cellA);
        assertFalse(cellB.isActive());
        assertFalse(this.world.isThereAnything(cellB.getX(), cellB.getY()));
        assertTrue(energy < cellA.getEnergy());
    }
}
