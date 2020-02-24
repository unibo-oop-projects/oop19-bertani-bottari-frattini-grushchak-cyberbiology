package color.filter;

import java.util.LinkedList;
import java.util.List;

/**
 * Implements a list with all possible color filters that can be chosen.
*/
public class ColorfilterListImpl implements ColorfilterList {
    private List<String> colorfilterList = new LinkedList<>();
    public ColorfilterListImpl() {
        this.colorfilterList.add(Filters.AGE.getName());
        this.colorfilterList.add(Filters.ENERGY.getName());
        this.colorfilterList.add(Filters.NUTRITION.getName());
    }
    /**
     *@return list of strings showing possible color filters
    */
    public final List<String> getList() {
        return this.colorfilterList;
    }
}
