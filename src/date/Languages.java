package date;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 *describes the languages in which the program can be taught-in.
 */
public enum Languages {

     /**
     *describes language English.
     */
     ENGLISH("English", 0),
    /**
     *describes language Italian.
     */
     ITALIAN("Italiano", 1); 

     private String name;
     private int value;

     Languages(final String name, final int value) { 
         this.name = name;
         this.value = value;
     }
     public String getName() {
         return name;
     }
     public int getValue() {
         return value;
     }
     public static Languages getEnum(final int value) {
         Optional<Languages> language = Arrays.asList(Languages.values()).stream().filter(l -> l.getValue() == value).findFirst();
         if (language.isPresent()) {
             return language.get();
         } else {
             throw new IllegalArgumentException();
         }
     }

}
