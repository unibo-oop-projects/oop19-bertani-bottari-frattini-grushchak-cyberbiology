package data;

import color.filter.Filters;

/**
 * Interface containing all the necessary values for the program entered by the user or taken by default.
 * 
 */
public interface DataProgram {

    /**
     * @return the value of the maximum age of each cell
     */
    int getMaxAge();

    /**
     * @return the value of the maximum energy of each cell
     */
    int getMaxEnergy();

    /**
     * @return the value of the maximum sun light of each cell
     */
    int getMaxLight();

    /**
     * @return the number of frame after which the world will have to be updated
     */
    int getUpDateView();

    /**
     * @return the value of the height of the world returns
     */
    int getWorldHeight();

    /**
     * @return the value of the width of the world returns
     */
    int getWorldWidth();

    /**
     * @return the value of the hue that will be used by the filter
     */
    float getHueColor();

    /**
     * @return the type of filter you are going to use to view the world
     */
    Filters getColorFilter();
}
