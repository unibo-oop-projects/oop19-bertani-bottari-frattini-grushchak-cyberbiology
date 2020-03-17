package model.properties.defaultdata;

/**
 * 
 * Every enum contains a container with limits and default value of different utilities utilized by world.
 *
 */
public enum WorldDefaultDataEnum implements DefaultDataEnum {
    /**
     * Contains the minimum, maximum and default integer world height size.
     */
    WORLD_HEIGHT(new DefaultDataContainerImpl<Integer>(10, 150, 75)),
    /**
     * Contains the minimum, maximum and default integer world width size.
     */
    WORLD_WIDTH(new DefaultDataContainerImpl<Integer>(10, 200, 100));

    private final DefaultDataContainer<? extends Number> data;

    WorldDefaultDataEnum(final DefaultDataContainer<? extends Number> data) {
        this.data = data;
    }

    @Override
    public DefaultDataContainer<? extends Number> getData() {
        return this.data;
    }
}
