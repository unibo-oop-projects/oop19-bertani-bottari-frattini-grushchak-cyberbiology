package file.data.input;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import color.filter.Filters;
import model.properties.defaultdata.ViewDefaultDataEnum;
import model.world.initialization.Modality;

class TestFileGet {

    
    @Test
    void test() {
        // GENERAL TEST
        final FileSet setterTest = new FileSetImpl();
        setterTest.addtoFile(10, 20, 30, 40, 50, 60, 70, 2, Modality.RANDOM_GENOME_CELLS, (float) 0.2, (float) 0.1, (float) 0.7);

        FileGetSetting getterTest = new FileGetSettingImpl();
        assertEquals(10, getterTest.getMaxEnery());
        assertEquals(20, getterTest.getSunLight());
        assertEquals(30, getterTest.getSizeGenoma());
        assertEquals(40, getterTest.getMaxAge());
        assertEquals(50, getterTest.getHeightWorld());
        assertEquals(60, getterTest.getWidthWorld());
        assertEquals(70, getterTest.getUpDateView());
        assertEquals(Filters.NUTRITION, getterTest.getColorFilter());
        assertEquals(Modality.RANDOM_GENOME_CELLS, getterTest.getMod());
        assertEquals((float) 0.2, getterTest.getSunPenetration());
        assertEquals((float) 0.1, getterTest.getMineralDepth());
        assertEquals((float) 0.7, getterTest.getHue());


        // WHITOUT HUE TEST
        FileSet setterHueTest = new FileSetImpl();

        setterHueTest.addtoFile(15, 25, 35, 45, 55, 65, 75, 0, Modality.SINGLE_PHOTOSYNTHESIS_CELL, (float) 0.6, (float) 0.4);

        FileGetSetting getterHueTest = new FileGetSettingImpl();
        assertEquals(15, getterHueTest.getMaxEnery());
        assertEquals(25, getterHueTest.getSunLight());
        assertEquals(35, getterHueTest.getSizeGenoma());
        assertEquals(45, getterHueTest.getMaxAge());
        assertEquals(55, getterHueTest.getHeightWorld());
        assertEquals(65, getterHueTest.getWidthWorld());
        assertEquals(75, getterHueTest.getUpDateView());
        assertEquals(Filters.AGE, getterHueTest.getColorFilter());
        assertEquals(Modality.SINGLE_PHOTOSYNTHESIS_CELL, getterHueTest.getMod());
        assertEquals((float) 0.6, getterHueTest.getSunPenetration());
        assertEquals((float) 0.4, getterHueTest.getMineralDepth());
        assertEquals(ViewDefaultDataEnum.COLOR_HSB_RANGE.getData().getDafaultValue().floatValue(), getterHueTest.getHue());


        // EXEPTION TYPE FILTER TEST
        FileSet setterExepTest = new FileSetImpl();

        setterExepTest.addtoFile(15, 25, 35, 45, 55, 65, 75, 5, Modality.SINGLE_PHOTOSYNTHESIS_CELL, (float) 0.6, (float) 0.4);

        FileGetSetting getterExepTest = new FileGetSettingImpl();
        assertEquals(15, getterExepTest.getMaxEnery());
        assertEquals(25, getterExepTest.getSunLight());
        assertEquals(35, getterExepTest.getSizeGenoma());
        assertEquals(45, getterExepTest.getMaxAge());
        assertEquals(55, getterExepTest.getHeightWorld());
        assertEquals(65, getterExepTest.getWidthWorld());
        assertEquals(75, getterExepTest.getUpDateView());
        assertThrows(IllegalArgumentException.class, () -> getterExepTest.getColorFilter());
        assertEquals(Modality.SINGLE_PHOTOSYNTHESIS_CELL, getterExepTest.getMod());
        assertEquals((float) 0.6, getterExepTest.getSunPenetration());
        assertEquals((float) 0.4, getterExepTest.getMineralDepth()); 
        assertEquals(ViewDefaultDataEnum.COLOR_HSB_RANGE.getData().getDafaultValue().floatValue(), getterExepTest.getHue());
    }

}
