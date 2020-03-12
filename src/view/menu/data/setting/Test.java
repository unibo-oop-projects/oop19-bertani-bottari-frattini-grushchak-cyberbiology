package view.menu.data.setting;

import date.LanguageImpl;

public class Test {

    public static void main(final String[] args) throws java.io.IOException {
        //DataMenu firstMenu = new DataMenuImpl();
        //firstMenu.showDataMenu();

        AddColorChoose c = new AddColorChoose(new LanguageImpl());
        c.getElem();
        System.out.println("FINE" + c.getValue());
    }

}
