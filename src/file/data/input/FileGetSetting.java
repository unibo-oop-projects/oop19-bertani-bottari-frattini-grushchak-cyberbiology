package file.data.input;

import color.filter.Filters;
/**
 * Class that takes from file and returns user set values
 *
 */
public interface FileGetSetting {

     /**
     * @return the maxEnergy of the cell
     */
    int getMaxEnery();

    /**
     * @return the maxSunLight of the cell
     */
    int getSunLight();
    /**
     * @return the the world height
     */
    int getHeightWorld();

    /**
     * @return the the world width
     */
    int getWidthWorld();

    /**
     * @return number of frames after which the graphical user interface must be updated
     */
    int getUpDateFrame();

      /**
     * @return enum corresponding to the chosen filter
     */
    Filters getColorFilter();

    /**
     * @return the hue of the filter 
     */
    float getHue();

}
