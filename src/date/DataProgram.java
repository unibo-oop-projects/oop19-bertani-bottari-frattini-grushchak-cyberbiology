package date;

import color.filter.Filters;

public class DataProgram {
    private int maxEnergy = 100;
    private int maxLight = 50;
    private int upDateView = 5;
    private int numCellMax = 2500;
    private int numCellStart = 1;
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
     * @return the numCellStart
     */
    public int getNumCellStart() {
        return numCellStart;
    }

    /**
     * @return the colorFilter
     */
    public Filters getColorFilter() {
        return colorFilter;
    }

    /**
     * @return the numCellMax
     */
    public int getNumCellMax() {
        return numCellMax;
    }

}
