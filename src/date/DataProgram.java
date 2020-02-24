package date;

public class DataProgram {
    private static int maxEnergy;
    private static int maxLight;
    private static int maxAge;
    private static int upDateView;
    private static int numCellStart;
    private static color.filter.Filters colorFilter;

    public DataProgram(final int maxEnergy, final int maxLight, final int maxAge, final int upDateView, 
            final int numCellStart, final color.filter.Filters colorFilter) {
        DataProgram.maxAge = maxAge;
        DataProgram.maxEnergy = maxEnergy;
        DataProgram.maxLight = maxLight;
        DataProgram.upDateView = upDateView;
        DataProgram.numCellStart = numCellStart;
        DataProgram.colorFilter = colorFilter;
    }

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
    public static color.filter.Filters getColorFilter() {
        return colorFilter;
    }

    /**
     * @return the maxAge
     */
    public static int getMaxAge() {
        return maxAge;
    }

}
