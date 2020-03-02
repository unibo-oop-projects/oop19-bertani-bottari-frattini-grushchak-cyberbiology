package view.menu.language;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.File;
import java.net.URL;
import java.util.LinkedList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import date.LanguageSet;
import date.LanguageImpl;
import date.Languages;
import utilities.DimensionComponent;
import view.menu.data.setting.DataMenu;
import view.menu.data.setting.DataMenuImpl;

public class LanguageMenuImpl extends JFrame implements LanguageMenu {

    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private final List<JRadioButton> buttons = new LinkedList<>();

    public LanguageMenuImpl() {
        this.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        this.setSize(DimensionComponent.LANGUAGE_MENU_FRAME.getDimension());
        this.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        panel.add(addLogo());
        panel.add(addLanguage());

    }

    @Override
    public final void showLanguageMenu() {
        this.setVisible(true);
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
        List<String> languages = new LinkedList<>(List.of(Languages.ITALIAN.getName(), Languages.ENGLISH.getName()));
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        languages.forEach(l -> {
            JRadioButton jb = new JRadioButton(l);
            if (l.equals(Languages.ENGLISH.getName())) {
                jb.setSelected(true);
            }
            jb.addActionListener(a -> {
                buttons.forEach(but -> but.setSelected(false));
                jb.setSelected(true);
            });
            buttons.add(jb);
        });

        panel.add(new JLabel("Select language: "));
        buttons.forEach(jb -> panel.add(jb));

        panel.add(addButtonStart());

        return panel;
    }

    private JButton addButtonStart() {
        LanguageSet l = new LanguageImpl();
        JButton start = new JButton("START");
        start.addActionListener(a -> {
            l.setcurrentbundle(buttons.stream().filter(jb -> jb.isSelected()).findFirst().get().getText());
            this.dispose();
            DataMenu secondMenu = new DataMenuImpl();
            secondMenu.showDataMenu();
        });
        return start;
    }

}
