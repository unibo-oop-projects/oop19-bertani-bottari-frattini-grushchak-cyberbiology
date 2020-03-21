package data;

import color.filter.Filters;
import file.data.input.FileGetSetting;
import file.data.input.FileGetSettingImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;
import model.properties.defaultdata.ViewDefaultDataEnum;
import model.properties.defaultdata.WorldDefaultDataEnum;

/**
 * Class containing all the necessary values for the program entered by the user or taken by default.
 */
public class DataProgramImpl implements DataProgram {
    private int maxEnergy = CellsDefaultDataEnum.MAX_CELL_ENERGY.getData().getDafaultValue().intValue();
    private int maxLight = GenesDefaultDataEnum.SUN_ENERGY.getData().getDafaultValue().intValue();
    private int upDateView = ViewDefaultDataEnum.UPDATE_VIEW.getData().getDafaultValue().intValue();
    private int worldHeight = WorldDefaultDataEnum.WORLD_HEIGHT.getData().getDafaultValue().intValue();
    private int worldWidth = WorldDefaultDataEnum.WORLD_WIDTH.getData().getDafaultValue().intValue();
    private int maxAge = CellsDefaultDataEnum.MAX_AGE.getData().getDafaultValue().intValue();

    private Filters colorFilter = Filters.AGE;
    private float hueColor = 0;
    private FileGetSetting file = new FileGetSettingImpl();

    public final int getMaxAge() {
        return maxAge;
    }

    public final float getHueColor() {
        if (hueColor != file.getHue()) {
            hueColor = file.getHue();
            System.out.println("IN CHECK DATA: " + hueColor);
        }
        return hueColor;
    }

    public final int getMaxEnergy() {
        if (maxAge != file.getMaxEnery()) {
            maxAge = file.getMaxEnery();
        }
        return maxEnergy;
    }

    public final int getMaxLight() {
        if (maxLight != file.getSunLight()) {
            maxLight = file.getSunLight();
        }
        return maxLight;
    }

    public final int getUpDateView() {
        if (upDateView != file.getUpDateFrame()) {
            upDateView = file.getUpDateFrame();
        }
        return upDateView;
    }

    public final Filters getColorFilter() {
        if (colorFilter != file.getColorFilter()) {
            colorFilter = file.getColorFilter();
        }
        return colorFilter;
    }

    public final int getWorldHeight() {
        if (worldHeight != file.getHeightWorld()) {
            worldHeight = file.getHeightWorld();
        }
        return worldHeight;
    }

    public final int getWorldWidth() {
        if (worldWidth != file.getWidthWorld()) {
            worldWidth = file.getWidthWorld();
        }
        return worldWidth;
    }

}
