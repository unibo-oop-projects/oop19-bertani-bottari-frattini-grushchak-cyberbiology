package model.properties;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

public class TestProperties {

    @Test
    public void genesBuilderTest() {
        GenesDataBuilder builder = new GenesDataImpl.GenesDataBuilderImpl();
        GenesData data = builder.setCostOfReproduction(200)
                                .setMineralsAbsorption(3)
                                .setMineralsDepth(0.5F)
                                .setMutationRate(0.2F)
                                .setNumberOfGenes(40)
                                .setNutritionOfDeadCell(300)
                                .setSunEnergy(15)
                                .setSunPenetration(0.4F)
                                .build();
        assertEquals(200, data.getCostOfReproduction());
        assertEquals(3, data.getMineralsAbsorption());
        assertEquals(0.5F, data.getMineralsDepth());
        assertEquals(0.2F, data.getMutationRate());
        assertEquals(40, data.getNumberOfGenes());
        assertEquals(300, data.getNutritionOfDeadCell());
        assertEquals(15, data.getSunEnergy());
        assertEquals(0.4F, data.getSunPenetration());

    }
    
    @Test(expected = IllegalArgumentException.class)
    public void genesBuilderExeptionTest() {
        GenesDataBuilder builder = new GenesDataImpl.GenesDataBuilderImpl();
        GenesData data = builder.setNumberOfGenes(33).build();
    }
    
}
