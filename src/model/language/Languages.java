package model.language;

import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;

/**
 *Describes the possible languages into which the program can be translated.
 *
 */
public enum Languages {

     /**
     *Describes language English.
     */
     ENGLISH("English", Locale.US),
    /**
     *Describes language Italian.
     */
     ITALIAN("Italiano", Locale.ITALY),
    /**
     *Describes language Spanish.
     */
     ESPANOL("Español", new Locale("es", "ES")); 

     private String name;
     private Locale loc;

     Languages(final String name, final Locale loc) { 
         this.name = name;
         this.loc = loc;
     }

     /**
      * Method that returns the name of the corresponding enum.
      * @return name
      */
     public String getName() {
         return name;
     }

     /**
      * Method that returns the room to set a bundle, of the corresponding enum.
      * @return Locale
      */
     public Locale getLocale() {
         return loc;
     }

     /**
      * Calculates the Languages enum relating to the specified value.
      * @param name the name relative to the enum you want to look for
      * @return enum Languages related to the value entered
      * @throws IllegalArgumentException if the value entered does not belong to any enum Languages
      */
     public static Languages getEnum(final String name) {
         Optional<Languages> language = Arrays.asList(Languages.values()).stream().filter(l -> l.getName().equals(name)).findFirst();
         if (language.isPresent()) {
             return language.get();
         } else {
             throw new IllegalArgumentException();
         }
     }

}
