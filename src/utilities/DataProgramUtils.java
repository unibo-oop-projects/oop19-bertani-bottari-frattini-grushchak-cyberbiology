package utilities;

import color.filter.Filters;
import file.data.input.FileGetSetting;
import file.data.input.FileGetSettingImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;
import model.properties.defaultdata.ViewDefaultDataEnum;
import model.properties.defaultdata.WorldDefaultDataEnum;
import model.world.initialization.Modality;

/**
 * Utility class containing all the values necessary for the operation of the program entered by the user or taken for default.
 */
public final class DataProgramUtils {
    private static int maxEnergy = CellsDefaultDataEnum.MAX_CELL_ENERGY.getData().getDafaultValue().intValue();
    private static int maxLight = GenesDefaultDataEnum.SUN_ENERGY.getData().getDafaultValue().intValue();
    private static int sizeGenoma = CellsDefaultDataEnum.GENOME_SIZE.getData().getDafaultValue().intValue();
    private static int maxAge = CellsDefaultDataEnum.MAX_AGE.getData().getDafaultValue().intValue();
    private static int upDateView = ViewDefaultDataEnum.UPDATE_VIEW.getData().getDafaultValue().intValue();
    private static int worldHeight = WorldDefaultDataEnum.WORLD_HEIGHT.getData().getDafaultValue().intValue();
    private static int worldWidth = WorldDefaultDataEnum.WORLD_WIDTH.getData().getDafaultValue().intValue();
    private static Filters colorFilter = Filters.AGE;
    private static Modality modProg = Modality.SINGLE_PHOTOSYNTHESIS_CELL;
    private static float hueColor = ViewDefaultDataEnum.COLOR_HSB_RANGE.getData().getDafaultValue().intValue();
    private static float sunPenetration = GenesDefaultDataEnum.SUN_PENETRATION.getData().getDafaultValue().intValue();
    private static float mineralDepth = GenesDefaultDataEnum.MINERALS_DEPTH.getData().getDafaultValue().intValue();
    private static FileGetSetting file = new FileGetSettingImpl();

    private DataProgramUtils() {
    }

    /**
     * Method that returns the modality in which the program will take place either with random gene or with gene 
     * given by photosynthesis set by the user.
     * @return modality
     */
    public static Modality getModProg() {
        if (modProg != file.getMod()) {
            modProg = file.getMod();
        }
        return modProg;
    }

    /**
     * Method that gives back the maximum age, so the maximum number of days a cell can live set by the user.
     * @return maximum age
     */
    public static int getMaxAge() {
        if (maxAge != file.getMaxAge()) {
            maxAge = file.getMaxAge();
        }
        return maxAge;
    }

    /**
     * Method that returns the hue used by color filters set by the user.
     * @return hue
     */
    public static float getHueColor() {
        if (hueColor != file.getHue()) {
            hueColor = file.getHue();
        }
        return hueColor;
    }

    /**
     * Method that returns the maximum energy that can be stored by a single cell set by the user.
     * @return maximum energy
     */
    public static int getMaxEnergy() {
        if (maxAge != file.getMaxEnery()) {
            maxAge = file.getMaxEnery();
        }
        return maxEnergy;
    }

    /**
     * Method that returns the maximum value of energy that a cell can obtain through photosynthesis set by the user.
     * @return maximum value of energy that a cell can obtain
     */
    public static int getMaxLight() {
        if (maxLight != file.getSunLight()) {
            maxLight = file.getSunLight();
        }
        return maxLight;
    }

    /**
     * Method that returns the number of seconds each time you want to update the graphical user interface set by the user.
     * @return number of seconds each time you want to update the graphical user interface
     */
    public static int getUpDateView() {
        if (upDateView != file.getUpDateView()) {
            upDateView = file.getUpDateView();
        }
        return upDateView;
    }

    /**
     * Method that returns color filter type to display the world set by the user.
     * @return color filter type
     */
    public static Filters getColorFilter() {
        if (colorFilter != file.getColorFilter()) {
            colorFilter = file.getColorFilter();
        }
        return colorFilter;
    }

    /**
     * Method that returns the number of cells present in the height of the world set by the user.
     * @return number of cells in height
     */
    public static int getWorldHeight() {
        if (worldHeight != file.getHeightWorld()) {
            worldHeight = file.getHeightWorld();
        }
        return worldHeight;
    }

    /**
     * Method that returns the number of cells present in the width of the world set by the user.
     * @return number of cells in width
     */
    public static int getWorldWidth() {
        if (worldWidth != file.getWidthWorld()) {
            worldWidth = file.getWidthWorld();
        }
        return worldWidth;
    }

    /**
     * Method that returns the percentage of the lines from the top where the totality of the sun will be present,
     * set by the user.
     * @return percentage of lines whit sun
     */
    public static float getSunPenetration() {
        if (sunPenetration != file.getSunPenetration()) {
            sunPenetration = file.getSunPenetration();
        }
        return sunPenetration;
    }

    /**
     * Method that returns the value of the length of the genome, therefore the number of genes that constitute it,
     *  set by the user.
     * @return length of the genome
     */
    public static int getSizeGenoma() {
        if (sizeGenoma != file.getSizeGenoma()) {
            sizeGenoma = file.getSizeGenoma();
        }
        return sizeGenoma;
    }

    /**
     * Method that returns the percentage of rows from the bottom where the totality of the ore will be present, set by the user.
     * @return percentage of lines whit mineral
     */
    public static float getMineralDepth() {
        if (mineralDepth != file.getMineralDepth()) {
            mineralDepth = file.getMineralDepth();
        }
        return mineralDepth;
    }

}
