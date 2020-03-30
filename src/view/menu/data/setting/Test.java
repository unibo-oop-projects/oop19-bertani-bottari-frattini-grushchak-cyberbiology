package view.menu.data.setting;

import model.language.Languages;

public class Test {
    // Launch DataMenu with language passed per parameter
    public static void main(final String[] args) throws java.io.IOException {
        AddColorChoose c = new AddColorChoose(Languages.ITALIAN);
        c.getElem();
        System.out.println("FINE" + c.getValue());
    }

}
