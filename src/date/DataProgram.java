package date;

import color.filter.Filters;

public class DataProgram {
    private static int maxEnergy = 100;
    private static int maxLight = 50;
    private static int upDateView = 5;
    private static int numCellMax = 2500;
    private static int numCellStart = 1;
    private static Filters colorFilter = Filters.AGE;

    /**
     * @return the maxEnergy
     */
    public static int getMaxEnergy() {
        return maxEnergy;
    }

    /**
     * @return the maxLight
     */
    public static int getMaxLight() {
        return maxLight;
    }

    /**
     * @return the upDateView
     */
    public static int getUpDateView() {
        return upDateView;
    }

    /**
     * @return the numCellStart
     */
    public static int getNumCellStart() {
        return numCellStart;
    }

    /**
     * @return the colorFilter
     */
    public static Filters getColorFilter() {
        return colorFilter;
    }

    /**
     * @return the numCellMax
     */
    public static int getNumCellMax() {
        return numCellMax;
    }

}
