package view.menu.data.setting;

import model.language.Language;
import model.language.Languages;

public class TestColorChoose {

    // Launch AddColorChoose with default language
    public static void main(final String[] args) throws java.io.IOException {
        new Language().setcurrentbundle(Languages.ITALIAN.getValue());
        AddColorChoose c = new AddColorChoose();
        c.getElem();
    }

}
