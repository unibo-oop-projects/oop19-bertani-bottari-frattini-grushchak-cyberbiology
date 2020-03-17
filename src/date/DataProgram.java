package date;

import color.filter.Filters;
import file.data.input.FileGetSetting;
import file.data.input.FileGetSettingImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;
import model.properties.defaultdata.ViewDefaultDataEnum;
import model.properties.defaultdata.WorldDefaultDataEnum;

public class DataProgram {
    private int maxEnergy = CellsDefaultDataEnum.MAX_CELL_ENERGY.getData().getDafaultValue().intValue();
    private int maxLight = GenesDefaultDataEnum.SUN_ENERGY.getData().getDafaultValue().intValue();
    private int upDateView = ViewDefaultDataEnum.UPDATE_VIEW.getData().getDafaultValue().intValue();
    private int worldHeight = WorldDefaultDataEnum.WORLD_HEIGHT.getData().getDafaultValue().intValue();
    private int worldWidth = WorldDefaultDataEnum.WORLD_WIDTH.getData().getDafaultValue().intValue();
    private int maxAge = CellsDefaultDataEnum.MAX_AGE.getData().getDafaultValue().intValue();
    private Filters colorFilter = Filters.AGE;
    private float hueColor = 0;
    private FileGetSetting file = new FileGetSettingImpl();

    /**
     * @return the maxAge
     */
    public int getMaxAge() {
        return maxAge;
    }

    /**
     * @return the hueColor
     */
    public float getHueColor() {
        if (hueColor != file.getHue()) {
            hueColor = file.getHue();
            System.out.println("IN CHECK DATA: " + hueColor);
        }
        return hueColor;
    }

    /**
     * @return the maxEnergy
     */
    public int getMaxEnergy() {
        if (maxAge != file.getMaxEnery()) {
            maxAge = file.getMaxEnery();
        }
        return maxEnergy;
    }

    /**
     * @return the maxLight
     */
    public int getMaxLight() {
        if (maxLight != file.getSunLight()) {
            maxLight = file.getSunLight();
        }
        return maxLight;
    }

    /**
     * @return the upDateView
     */
    public int getUpDateView() {
        if (upDateView != file.getUpDateFrame()) {
            upDateView = file.getUpDateFrame();
        }
        return upDateView;
    }

    /**
     * @return the colorFilter
     */
    public Filters getColorFilter() {
        if (colorFilter != file.getColorFilter()) {
            colorFilter = file.getColorFilter();
        }
        return colorFilter;
    }

    /**
     * @return the wordlHeight
     */
    public int getWorldHeight() {
        if (worldHeight != file.getHeightWorld()) {
            worldHeight = file.getHeightWorld();
        }
        return worldHeight;
    }

    /**
     * @return the wordlWidth
     */
    public int getWorldWidth() {
        if (worldWidth != file.getWidthWorld()) {
            worldWidth = file.getWidthWorld();
        }
        return worldWidth;
    }

}
