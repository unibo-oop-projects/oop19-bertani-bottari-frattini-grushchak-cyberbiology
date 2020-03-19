package model.properties.defaultdata;

/**
 * 
 * Every enum contains a container with limits and default value of different
 * utilities utilized by view.
 *
 */
public enum ViewDefaultDataEnum implements DefaultDataEnum {
    /**
     * Contains integer values of the minimum, maximum and default number that represents after how
     * many cycles the world must be redesigned on screen.
     */
    UPDATE_VIEW(new DefaultDataContainerImpl<Integer>(1, 50, 5));

    private final DefaultDataContainer<? extends Number> data;

    ViewDefaultDataEnum(final DefaultDataContainer<? extends Number> data) {
        this.data = data;
    }

    @Override
    public DefaultDataContainer<? extends Number> getData() {
        return this.data;
    }
}
