package model.properties.cells;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import model.genome.decryptor.GeneDecryptor;
import model.genome.decryptor.GeneDecryptorImpl;
import model.genome.factory.GenesFactory;
import model.genome.factory.GenesFactoryImpl;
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
    private CellDataBuilder builder;

//    /**
//     * Before each.
//     */
//    @BeforeEach
//    public void init() {
//        final GenesData genesData = new GenesDataBuilderImpl(new WorldImp(10, 10)).build();
//        final GeneDecryptor decryptor = new GeneDecryptorImpl(genesData, );
//        final GenesFactory factory = new GenesFactoryImpl(genesData);
//        this.builder =  new CellDataBuilderImpl(decryptor, factory);
//    }

    /**
     * Test correct working of the builder.
     */
    @Test
    public void testCellBuilder() {
        final int age = 666;
        final CellData data = this.builder.setMaxAge(age).build();

        assertEquals(CellsDefaultDataEnum.TURN_COST.getData().getDafaultValue(), data.getTurnCost(), "test turn cost");
        assertEquals(CellsDefaultDataEnum.GENOME_SIZE.getData().getDafaultValue(), data.getGenomeSize(), "test genome size");
        assertEquals(age, data.getMaxAge(), "test max age");
    }

    /**
     * Test correct launch of IllegalArgumenException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testCellBuilderArgumentException() {
        this.builder.setTurnCost(-1).build();

    }

    /**
     * Test correct launch of IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void testCellBuilderStateException() {
        this.builder.build();
        this.builder.setMaxAge(1000);

    }
}
