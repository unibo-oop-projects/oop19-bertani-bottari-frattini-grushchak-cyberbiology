package application;

import view.menu.language.LanguageMenu;
import view.menu.language.LanguageMenuImpl;

/**
 * 
 * The main class of application.
 *
 */
final class CyberBiology {

    private final LanguageMenu languageMenu;

    private CyberBiology() {
        this.languageMenu = new LanguageMenuImpl();
    }
    private void start() {
        this.languageMenu.showLanguageMenu();
    }

    /**
     * @param arg unused.
     */
    public static void main(final String... arg) {
        new CyberBiology().start();
    }
}
