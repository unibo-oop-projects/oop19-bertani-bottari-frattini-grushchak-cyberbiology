package view.menu.language;

public final class TestLanguageMenu {

    private TestLanguageMenu() { };

    /**
     * Launch LanguageMenu.
     * @param args default
     * @throws java.io.IOException default
     */
    public static void main(final String[] args) {
        final LanguageMenu firstMenu = new LanguageMenuImpl();
        firstMenu.showLanguageMenu();
    }
}
