package model.properties.defaultdata;

/**
 * 
 * A interface that give access to default data.
 *
 */
public interface DefaultDataEnum {
    /**
     * @return container with data.
     */
    DefaultDataContainer<? extends Number> getData();

}
