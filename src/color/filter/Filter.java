package color.filter;

import java.awt.Color;

import model.cell.Cell;

public interface Filter {

    Color getColor(Cell c);

}
