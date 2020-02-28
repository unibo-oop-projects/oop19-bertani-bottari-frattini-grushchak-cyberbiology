package model.properties.defaultdata;

/**
 * 
 * A class that contains the possible range and a default value of genes data.
 *
 */
public class DefaultDataContainerImpl implements DefaultDataContainer {

    private final int min;
    private final int max;
    private final int defaultValue;

    DefaultDataContainerImpl(final int min, final int max, final int defaultValue) {
        if (min > max || defaultValue < min || defaultValue > max) {
            throw new IllegalArgumentException();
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
