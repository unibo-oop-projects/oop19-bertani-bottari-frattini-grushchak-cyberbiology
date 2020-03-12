package color.filter;

import java.util.Arrays;
import java.util.Optional;

/**
 *describes all possible color filters in the program.
 */
public enum Filters {
    /**
    *describes the filter that colors the cells according to their age.
    */
    AGE("Age", 0), 
    /**
    *describes the filter that colors the cells according to their energy.
    */
    ENERGY("Energy", 1), 
    /**
    *describes the filter that colors the cells according to their type of nutrition.
    */
    NUTRITION("Nutrition", 2);

    private String name;
    private int value;
    Filters(final String name, final int value) { 
        this.name = name;
        this.value = value;
    }
    public String getName() {
        return name;
    }
    public int getValue() {
        return value;
    }

    /**
     *@param name with name of enum Filters
     *@return enum Filter corresponding to the string inserted
    */
    public static Filters getEnum(final String name) {
       Optional<Filters> filter = Arrays.asList(Filters.values()).stream().filter(x -> x.getName().equals(name)).findFirst();
       if (filter.isPresent()) {
           return filter.get();
       } else {
           throw new IllegalArgumentException();
       }
    }

    /**
     *@param value with value of enum Filters
     *@return enum Filter corresponding to the value inserted
    */
    public static Filters getEnum(final int value) {
        Optional<Filters> filter = Arrays.asList(Filters.values()).stream().filter(x -> x.getValue() == value).findFirst();
        if (filter.isPresent()) {
            return filter.get();
        } else {
            throw new IllegalArgumentException();
        }
    }
}
