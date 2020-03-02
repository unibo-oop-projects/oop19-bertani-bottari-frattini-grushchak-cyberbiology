package color.filter;

import java.awt.Color;

import model.cell.Cell;
import model.world.Square;

public interface Filter {

    Color getColor(Square square);

}
