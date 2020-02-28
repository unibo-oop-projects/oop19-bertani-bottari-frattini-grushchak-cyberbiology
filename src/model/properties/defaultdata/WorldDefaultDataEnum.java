package model.properties.defaultdata;

/**
 * 
 * Every enum contains a container with limits and default value of different utilities utilized by world.
 *
 */
public enum WorldDefaultDataEnum implements DefaultDataEnum {
    /**
     * Contains the minimum, maximum and default world height size.
     */
    WORLD_HEIGHT(new DefaultDataContainerImpl(100, 300, 200)),
    /**
     * Contains the minimum, maximum and default world width size.
     */
    WORLD_WIDTH(new DefaultDataContainerImpl(200, 600, 300));

    private final DefaultDataContainer data;

    WorldDefaultDataEnum(final DefaultDataContainer data) {
        this.data = data;
    }

    @Override
    public DefaultDataContainer getData() {
        return this.data;
    }
}
