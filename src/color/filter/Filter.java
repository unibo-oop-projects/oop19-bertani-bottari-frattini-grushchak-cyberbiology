package color.filter;

import java.awt.Color;

import model.world.Square;

public interface Filter {

    Color getColor(Square square);

}
