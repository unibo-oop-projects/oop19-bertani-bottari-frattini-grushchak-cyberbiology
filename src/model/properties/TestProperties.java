package model.properties;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

import model.properties.genes.GenesData;
import model.properties.genes.GenesDataBuilder;
import model.properties.genes.GenesDataBuilderImpl;
import model.world.World;
import model.world.WorldImp;

// Al moment serve per testare GenesDataBuilder. In futuro questa classe sarà sostituita con un'altra.
public class TestProperties {

    @Test
    public void genesBuilderTest() {
        GenesDataBuilder builder = new GenesDataBuilderImpl(new WorldImp(10,10));
        GenesData data = builder.setReproductionCost(200)
                                .setMineralsAbsorption(3)
                                .setMineralsDepth(50)
                                .setMutationRate(20)
                                .setNumberOfGenes(40)
                                .setNutritionOfDeadCell(300)
                                .setSunEnergy(15)
                                .setSunPenetration(50)
                                .build();
        assertEquals(200, data.getReproductionCost());
        assertEquals(3, data.getMineralsAbsorption());
        assertEquals(50, data.getMineralsDepth());
        assertEquals(20, data.getMutationRate());
        assertEquals(40, data.getNumberOfGenes());
        assertEquals(300, data.getNutritionOfDeadCell());
        assertEquals(15, data.getSunEnergy());
        assertEquals(50, data.getSunPenetration());

    }

    @Test(expected = IllegalArgumentException.class)
    public void genesBuilderExeptionTest() {
        GenesDataBuilder builder =new GenesDataBuilderImpl(new WorldImp(10,10));
        GenesData data = builder.setNumberOfGenes(33).build();
    }

}
