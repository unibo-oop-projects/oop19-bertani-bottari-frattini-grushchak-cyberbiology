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

    @Override
    public final List<Filters> getList() {
        return this.colorfilterList;
    }

    @Override
    public final int getValue(final String name) {
       return colorfilterList.stream().filter(x -> x.getName().equals(name)).findFirst().get().getValue();
    }

    @Override
    public final String getName(final int value) {
        return  getEnum(value).getName();
    }

    @Override
    public final Filters getEnum(final int value) {
        return colorfilterList.stream().filter(x -> x.getValue() == value).findFirst().get();
    }

}
