package color.filter;

import java.util.LinkedList;
import java.util.List;

/**
 * Implements a list with all possible color filters that can be chosen.
*/
public class ColorfilterListImpl implements ColorfilterList {
    private List<Filters> colorfilterList = new LinkedList<>();
    public ColorfilterListImpl() {
        this.colorfilterList.add(Filters.AGE);
        this.colorfilterList.add(Filters.ENERGY);
        this.colorfilterList.add(Filters.NUTRITION);
    }
    /**
     *@return list of strings showing possible color filters
    */
    public final List<Filters> getList() {
        return this.colorfilterList;
    }
}
