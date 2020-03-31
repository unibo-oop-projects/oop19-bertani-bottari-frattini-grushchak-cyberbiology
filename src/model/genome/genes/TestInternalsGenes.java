package model.genome.genes;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import model.direction.DirectionEnum;
import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.prefabCell.CellCreator;
import model.entity.cell.standard.prefabCell.CellCreatorImpl;
import model.genome.decryptor.GeneDecryptor;
import model.genome.decryptor.GeneDecryptorImpl;
import model.genome.factory.GenesEnum;
import model.genome.factory.GenesFactoryImpl;
import model.genome.factory.GenesTableImpl;
import model.properties.cells.CellDataBuilderImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.genes.GenesDataBuilderImpl;
import model.world.WorldImp;

/**
 * 
 * Simple tests for genes.
 *
 */
public class TestInternalsGenes {
    private CellCreator creator;
    private GeneDecryptor decryptor;

    /**
     * initialization.
     */
    @BeforeEach
    public void init() {
        this.decryptor = new GeneDecryptorImpl(
                CellsDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue().intValue(),
                new GenesTableImpl(
                        new GenesFactoryImpl(
                                new GenesDataBuilderImpl(new WorldImp(10, 10)).build())));

        this.creator = new CellCreatorImpl(new CellDataBuilderImpl(this.decryptor).build());
    }

    /**
     * Test genes that change direction of a cell.
     */
    @Test
    public void testChangeDirectionGenes() {
        final CellStandard cell = this.creator.newAllPhotosyntesisCell(0, 0);
        cell.setDirection(DirectionEnum.NORTH);
        cell.setGene(1, DirectionEnum.EAST.getIndex());
        cell.setGene(1, 0);

        assertFalse(cell.getDirection().equals(DirectionEnum.EAST));
        this.decryptor.getGeneOfEnum(GenesEnum.CHANGE_DIRECTION).launch(cell);
        assertTrue(cell.getDirection().equals(DirectionEnum.EAST));

        this.decryptor.getGeneOfEnum(GenesEnum.TURN_FROM_CURRENT_DIRECTION).launch(cell);
        assertFalse(cell.getDirection().equals(DirectionEnum.EAST));

        cell.setDirection(DirectionEnum.NORTH);
        this.decryptor.getGeneOfEnum(GenesEnum.HORIZONTALLY_ALIGNING).launch(cell);
        assertTrue(cell.getDirection() == DirectionEnum.EAST || cell.getDirection() == DirectionEnum.WEST);
    }

    /**
     * Test genes that use minerals.
     */
    @Test
    public void testMineralsGenes() {
        final CellStandard cell = this.creator.newAllPhotosyntesisCell(0, 9);
        cell.decrementEnergy(100);
        final int energy = cell.getEnergy();

        assertTrue(cell.getMineral() == 0);
        this.decryptor.getGeneOfEnum(GenesEnum.MINERALS_ABSORPTION).launch(cell);
        assertTrue(cell.getMineral() > 0);

        assertTrue(cell.getEnergy() == energy);
        this.decryptor.getGeneOfEnum(GenesEnum.DIGEST_MINERALS).launch(cell);
        assertTrue(cell.getEnergy() > energy);
    }

    /**
     * Test photosynthesis gene.
     */
    @Test
    public void testPhotosynthesisGene() {
        final CellStandard cell = this.creator.newAllPhotosyntesisCell(0, 0);
        cell.decrementEnergy(100);
        final int energy = cell.getEnergy();

        this.decryptor.getGeneOfEnum(GenesEnum.PHOTOSYNTHESIS).launch(cell);
        assertTrue(cell.getEnergy() > energy);
    }

}
