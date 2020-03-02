package date;

import color.filter.Filters;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;
import model.properties.defaultdata.ViewDefaultDataEnum;
import model.properties.defaultdata.WorldDefaultDataEnum;

public class DataProgram {
    private int maxEnergy = CellsDefaultDataEnum.MAX_CELL_ENERGY.getData().getDafaultValue();
    private int maxLight = GenesDefaultDataEnum.SUN_ENERGY.getData().getDafaultValue();
    private int upDateView = ViewDefaultDataEnum.UPDATE_VIEW.getData().getDafaultValue();
    private int wordlHeight = WorldDefaultDataEnum.WORLD_HEIGHT.getData().getDafaultValue();
    private int wordlWidth = WorldDefaultDataEnum.WORLD_WIDTH.getData().getDafaultValue();
    private int maxAge = CellsDefaultDataEnum.MAX_AGE.getData().getDafaultValue();

    /**
     * @return the maxAge
     */
    public int getMaxAge() {
        return maxAge;
    }

    /**
     * @return the hueColor
     */
    public int getHueColor() {
        return hueColor;
    }

    private Filters colorFilter = Filters.AGE;
    private int hueColor = 0;

    /**
     * @return the maxEnergy
     */
    public int getMaxEnergy() {
        return maxEnergy;
    }

    /**
     * @return the maxLight
     */
    public int getMaxLight() {
        return maxLight;
    }

    /**
     * @return the upDateView
     */
    public int getUpDateView() {
        return upDateView;
    }

    /**
     * @return the colorFilter
     */
    public Filters getColorFilter() {
        return colorFilter;
    }

    /**
     * @return the wordlHeight
     */
    public int getWordlHeight() {
        return wordlHeight;
    }

    /**
     * @return the wordlWidth
     */
    public int getWordlWidth() {
        return wordlWidth;
    }

}
