package data;

import java.util.Arrays;
import java.util.Optional;

/**
 *Describes the possible languages into which the program can be translated.
 *
 */
public enum Languages {

     /**
     *Describes language English.
     */
     ENGLISH("English", 0),
    /**
     *Describes language Italian.
     */
     ITALIAN("Italiano", 1),
    /**
     *Describes language Spanish.
     */
     ESPANOL("Español", 2); 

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

     /**
      * Calculates the Languages enum relating to the specified value.
      * @param value the value relative to the enum you want to look for
      * @return enum Languages related to the value entered
      * @throws IllegalArgumentException if the value entered does not belong to any enum Languages
      */
     public static Languages getEnum(final int value) {
         Optional<Languages> language = Arrays.asList(Languages.values()).stream().filter(l -> l.getValue() == value).findFirst();
         if (language.isPresent()) {
             return language.get();
         } else {
             throw new IllegalArgumentException();
         }
     }

}
