package model.properties.defaultdata;

/**
 * 
 * A interface for a container for different possible values of data.
 *
 */
public interface DefaultDataContainer {
    /**
     * @return a minimum value of enum.
     */
    int getMinimumValue();

    /**
     * @return a maximum value of enum.
     */
    int getMaximumValue();

    /**
     * @return a default value of enum.
     */
    int getDafaultValue();
}
