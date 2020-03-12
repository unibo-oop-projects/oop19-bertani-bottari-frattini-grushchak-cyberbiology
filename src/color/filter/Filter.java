package color.filter;

import java.awt.Color;

import model.world.Square;
import utilities.Pair;

public interface Filter {

    Color getColor(Pair<Integer, Integer> pos);

}
