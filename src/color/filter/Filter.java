package color.filter;

import java.awt.Color;
import java.util.Optional;

import model.entity.Entity;

public interface Filter {

    /*
     * TO DO
     */
    Color getColor(Optional<Entity> square);

}
