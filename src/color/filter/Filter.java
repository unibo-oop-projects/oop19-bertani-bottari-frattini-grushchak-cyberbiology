package color.filter;

import java.awt.Color;
import java.util.Optional;

import model.entity.Entity;

public interface Filter {

    /*
     * @returns the color of a given square depending on the chosen filter
     */
    Color getColor(Optional<Entity> square);

}
