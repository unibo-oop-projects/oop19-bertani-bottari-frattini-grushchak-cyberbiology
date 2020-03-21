package view.menu.language;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.File;
import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;

import data.LanguageImpl;
import data.LanguageSet;
import data.Languages;
import utilities.DimensionComponent;
import utilities.Icon;
import view.menu.data.setting.DataMenu;
import view.menu.data.setting.DataMenuImpl;

/**
 * Class that implements a window with the logo and the possibility to select the language.
 *
 */
public class LanguageMenuImpl extends JFrame implements LanguageMenu {

    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private final List<JRadioButtonMenuItem> buttons = new LinkedList<>();

    public LanguageMenuImpl() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);
        panel.add(addAll());
        panel.add(addButtonStart());
        this.setIconImage(Icon.LOGO.getIcon().getImage());
        this.setTitle("SELECT LANGUAGE");
        this.pack();
        this.setLocationRelativeTo(null);

    }

    @Override
    public final void showLanguageMenu() {
        this.setVisible(true);
    }

    private JPanel addAll() {
        JPanel panel = new JPanel();
        panel.setAlignmentY(CENTER_ALIGNMENT);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(addLogo());
        panel.add(addLanguage());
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

    private JPanel addLanguage() {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        Arrays.asList(Languages.values()).forEach(l -> {
            final URL iconURL = ClassLoader.getSystemResource("image" + File.separator + "language.flag." + l.getName() + ".png");
            final ImageIcon icon = new ImageIcon(iconURL);
            JRadioButtonMenuItem jb = new JRadioButtonMenuItem("" + (l.getValue() + 1), icon);
            jb.setIcon(icon);
            if (l.getValue() == Languages.ENGLISH.getValue()) {
                jb.setSelected(true);
            }
            jb.addActionListener(a -> {
                buttons.forEach(but -> but.setSelected(false));
                jb.setSelected(true);
            });
            buttons.add(jb);
            panel.add(jb);
        });

        return panel;
    }

    private JPanel addButtonStart() {
        JPanel panel = new JPanel();
        JButton start = new JButton("START");
        start.addActionListener(a -> {
            LanguageSet l = new LanguageImpl();
            l.setcurrentbundle(Integer.parseInt(buttons.stream().filter(jb -> jb.isSelected()).findFirst().get().getText())-1);
            this.dispose();
            DataMenu secondMenu = new DataMenuImpl();
            secondMenu.showDataMenu();
        });
        panel.add(start);
        return panel;
    }

}
