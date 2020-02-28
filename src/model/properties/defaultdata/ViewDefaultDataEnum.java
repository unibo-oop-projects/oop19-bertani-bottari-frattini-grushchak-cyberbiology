package model.properties.defaultdata;

/**
 * 
 * Every enum contains a container with limits and default value of different
 * utilities utilized by view.
 *
 */
public enum ViewDefaultDataEnum implements DefaultDataEnum {
    /**
     * Contains the minimum, maximum and default number that represents after how
     * many cycles the world must be redesigned on screen.
     */
    UPDATE_VIEW(new DefaultDataContainerImpl(1, 50, 5));

    private final DefaultDataContainer data;

    ViewDefaultDataEnum(final DefaultDataContainer data) {
        this.data = data;
    }

    @Override
    public DefaultDataContainer getData() {
        return this.data;
    }
}
