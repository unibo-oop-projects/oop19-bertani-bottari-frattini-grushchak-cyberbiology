package color.filter;

import java.awt.Color;
import java.util.Optional;

import model.entity.Entity;

public interface Filter {

    Color getColor(Optional<Entity> square);

}
