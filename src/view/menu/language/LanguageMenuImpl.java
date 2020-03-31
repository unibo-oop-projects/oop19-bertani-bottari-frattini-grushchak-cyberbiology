package view.menu.language;

import java.io.File;
import java.net.URL;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.language.Language;
import model.language.LanguageSet;
import model.language.Languages;
import utilities.DimensionComponent;
import utilities.Icon;
import view.menu.data.setting.AddElemValue;
import view.menu.data.setting.DataMenu;
import view.menu.data.setting.DataMenuImpl;

/**
 * Class that manages a window with the logo and the possibility to select the language.
 *
 */
public class LanguageMenuImpl extends JFrame implements LanguageMenu {

    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private AddElemValue<Languages> buttons = new ButtonLanguage();

    /**
     * Builder that implements a panel with the logo and as many radio buttons as there are languages that can be selected 
     * with their icons.
     */
    public LanguageMenuImpl() {
        this.getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.LINE_AXIS));
        this.add(addLogo());
        this.add(addLanguage());
        this.setIconImage(Icon.LOGO.getIcon().getImage());
        this.setTitle("SELECT LANGUAGE");
        this.pack();
        this.setLocationRelativeTo(null);

    }

    @Override
    public final void showLanguageMenu() {
        this.setVisible(true);
    }

    private JPanel addLanguage() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(buttons.getElem());
        panel.add(addButtonStart());
        return panel;
    }

    private JPanel addLogo() {
        final URL imgURL = ClassLoader.getSystemResource("image" + File.separator + "genomy.logo.png");
        final ImageIcon icon = new ImageIcon(imgURL);
        JPanel panel = new JPanel();
        panel.setSize(DimensionComponent.LOGO_IMAGE.getDimension());
        panel.add(new JLabel(icon));
        return panel;
    }

    private JPanel addButtonStart() {
        JPanel panel = new JPanel();
        JButton start = new JButton("START");
        start.addActionListener(a -> {
            LanguageSet l = new Language();
            l.setcurrentbundle(buttons.getValue().getValue());
            this.dispose();
            DataMenu secondMenu = new DataMenuImpl();
            secondMenu.showDataMenu();
        });
        panel.add(start);
        return panel;
    }

}
