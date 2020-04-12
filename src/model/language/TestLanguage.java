package model.language;

import static org.junit.Assert.assertEquals;

class TestLanguage {

    @org.junit.jupiter.api.Test
    void test() {

        LanguageSet l = new Language();

        //Test to check the return of correctly translated strings -> ENGLISH
        l.setcurrentbundle(Languages.ENGLISH);
        assertEquals("LIVING CELL", Language.getkeyofbundle("CellA"));
        assertEquals("DEAD CELL", Language.getkeyofbundle("CellD"));
        assertEquals("EMPTY", Language.getkeyofbundle("Empty"));
        assertEquals("STONE", Language.getkeyofbundle("Stone"));

        //Test to check the return of correctly translated strings -> ITALIANO
        l.setcurrentbundle(Languages.ITALIAN);
        assertEquals("CELLULA VIVA", Language.getkeyofbundle("CellA"));
        assertEquals("CELLULA MORTA", Language.getkeyofbundle("CellD"));
        assertEquals("VUOTA", Language.getkeyofbundle("Empty"));
        assertEquals("PIETRA", Language.getkeyofbundle("Stone"));

      //Test to check the return of correctly translated strings -> ESPANOL
        l.setcurrentbundle(Languages.ESPANOL);
        assertEquals("CÉLULA VIVA", Language.getkeyofbundle("CellA"));
        assertEquals("CÉLULA MUERTA", Language.getkeyofbundle("CellD"));
        assertEquals("VACÍO", Language.getkeyofbundle("Empty"));
        assertEquals("PIEDRA", Language.getkeyofbundle("Stone"));
    }

}
