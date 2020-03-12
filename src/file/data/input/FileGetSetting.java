package file.data.input;

import color.filter.Filters;

public interface FileGetSetting {

     /**
     * @return the maxEnergy
     */
    int getMaxEnery();

    /**
     * @return the maxSunLight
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
     * @return the hueColor
     */
    float getHue();

}
