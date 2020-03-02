package color.filter;

import java.util.List;

public interface ColorfilterList {
    /**
     *@return list of enum showing possible color filters
    */
    List<Filters> getList();

    /**
     *@param name di un enum Filters
     *@return the value of enum Filters
    */
    int getValue(String name);

    String getName(int value);
}
