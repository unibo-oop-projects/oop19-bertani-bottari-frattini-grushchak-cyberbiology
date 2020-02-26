package view.menu.language;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.image.ImageObserver;
import java.io.File;
import java.net.URL;
import java.text.AttributedCharacterIterator;
import java.util.LinkedList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class LanguageMenuImpl extends JFrame implements LanguageMenu {
    /*
     *  private final URL imgURL = ClassLoader.getSystemResource("background"+File.separator+"1.png");
    private final ImageIcon icon = new ImageIcon(imgURL);
*/

    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private final Dimension frameSize = new Dimension(screenSize.width / 3, screenSize.height / 5);
    private final Dimension iconSize = new Dimension(frameSize.width / 2, frameSize.height / 5);

    public LanguageMenuImpl() {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(frameSize);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        panel.add(addLogo());
        panel.add(addLanguage());
    }

    private JPanel addLogo() {
        final URL imgURL = ClassLoader.getSystemResource("image" + File.separator + "genomy.logo.png");
        final ImageIcon icon = new ImageIcon(imgURL);
        JPanel panel = new JPanel();
        panel.setSize(iconSize);
        panel.add(new JLabel(icon));
        return panel;
    }

    @Override
    public final void showLanguageMenu() {
        this.setVisible(true);
    }

    private JPanel addLanguage() {
        List<String> languages = new LinkedList<>(List.of("Italiano", "English"));
        List<JRadioButton> buttons = new LinkedList<>();
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        languages.forEach(l -> {
            JRadioButton jb = new JRadioButton(l);
            jb.addActionListener(a -> {
                buttons.forEach(but -> but.setSelected(false));
                jb.setSelected(true);
            });
            buttons.add(jb);
        });

        panel.add(new JLabel("Select language: "));
        buttons.forEach(jb -> panel.add(jb));

        return panel;
    }

}
