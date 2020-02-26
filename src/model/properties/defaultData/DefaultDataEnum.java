package model.properties.defaultData;

/**
 * 
 * A interface that returns different possible values of data.
 *
 */
public interface DefaultDataEnum {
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
    int getDafaultValur();

}
