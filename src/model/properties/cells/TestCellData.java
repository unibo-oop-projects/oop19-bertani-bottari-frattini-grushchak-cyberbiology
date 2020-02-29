package model.properties.cells;

import org.junit.Test;

import model.genome.decryptor.GeneDecryptor;
import model.genome.decryptor.GeneDecryptorImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.genes.GenesData;
import model.properties.genes.GenesDataBuilderImpl;
import model.world.WorldImp;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 
 * Tests of {@link CellDataBuilderImpl}.
 *
 */
public class TestCellData {
    private final GenesData genesData = new GenesDataBuilderImpl(new WorldImp(10,10)).build();
    private final GeneDecryptor decryptor = new GeneDecryptorImpl(genesData, 36);

    /**
     * Test correct working of the builder.
     */
    @Test
    public void testCellBuilder() {
        int age = 666;
        CellData data = new CellDataBuilderImpl(decryptor).setMaxAge(age).build();

        assertEquals(CellsDefaultDataEnum.TURN_COST.getData().getDafaultValue(), data.getTurnCost());
        assertEquals(CellsDefaultDataEnum.GENOME_SIZE.getData().getDafaultValue(), data.getGenomeSize());
        assertEquals(age, data.getMaxAge());
    }

    /**
     * Test correct launch of IllegalArgumenException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testCellBuilderArgumentException() {
        new CellDataBuilderImpl(decryptor).setTurnCost(-1).build();

    }

    /**
     * Test correct launch of IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void testCellBuilderStateException() {
        CellDataBuilder builder = new CellDataBuilderImpl(decryptor);
        builder.build();
        builder.setGenomeSize(36);

    }
}
