package view.menu.data.setting;

import model.language.Language;
import model.language.Languages;

public class Test {
    // Launch AddColorChoose with language passed per parameter
    public static void main(final String[] args) throws java.io.IOException {
        new Language().setcurrentbundle(Languages.ITALIAN.getValue());
        AddColorChoose c = new AddColorChoose();
        c.getElem();
        System.out.println("FINE" + c.getValue());
    }

}
