package model.properties.defaultdata;

/**
 * 
 * A class that contains the possible range and a default value of different data of application.
 *
 */
public class DefaultDataContainerImpl implements DefaultDataContainer {

    private final int min;
    private final int max;
    private final int defaultValue;

    /**
     * @param min          a possible minimum of value.
     * @param max          a possible maximum of value.
     * @param defaultValue a default value.
     * @throws IllegalArgumentException if min is greater than max, or defaultValue
     *                                  is less than min, or defaultValue is greater
     *                                  than max.
     */
    DefaultDataContainerImpl(final int min, final int max, final int defaultValue) {
        if (min > max || defaultValue < min || defaultValue > max) {
            throw new IllegalArgumentException("Illegal value of min, max or defaultValue.");
        }
        this.min = min;
        this.max = max;
        this.defaultValue = defaultValue;
    }

    @Override
    public final int getMinimumValue() {
        return this.min;
    }

    @Override
    public final int getMaximumValue() {
        return this.max;
    }

    @Override
    public final int getDafaultValue() {
        return this.defaultValue;
    }

}
