package view.menu.data.setting;

import model.language.Language;
import model.language.Languages;

public final class TestDataMenu {

    private TestDataMenu() { };

    /**
     * Launch DataMenu with default language.
     * @param args default
     * @throws java.io.IOException default
     */
    public static void main(final String[] args) throws java.io.IOException {
        new Language().setcurrentbundle(Languages.ITALIAN);
        final DataMenu d = new DataMenuImpl();
        d.showDataMenu();
    }

}
