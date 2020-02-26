package model.properties.defaultdata;

/**
 * 
 * A interface that returns different possible values of data.
 *
 */
public interface DefaultDataEnum {
    /**
     * Minimum of parameters is 0.
     */
    int MIN = 0;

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
