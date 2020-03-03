package color.filter;

import java.util.List;

public interface ColorfilterList {
    /**
     *@return list of enum showing possible color filters
    */
    List<Filters> getList();

    /**
     *@param name of enum Filters
     *@return the value of enum Filters
    */
    int getValue(String name);

    /**
     *@param value of value Filters
     *@return the name of the corresponding value
    */
    String getName(int value);

    /**
     *@param value of enum Filters
     *@return the Enum Filters of the corresponding value
    */
    Filters getEnum(int value);
}
