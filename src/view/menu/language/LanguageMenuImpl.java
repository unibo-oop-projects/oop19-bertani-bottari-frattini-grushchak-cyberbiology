package view.menu.language;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.LinkedList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class LanguageMenuImpl extends JFrame implements LanguageMenu {

    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private final Dimension frameSize = new Dimension(screenSize.width / 5, screenSize.height / 5);

    public LanguageMenuImpl() {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(frameSize);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        panel.add(addLanguage());
    }

    @Override
    public final void showLanguageMenu() {
        this.setVisible(true);
    }

    private JPanel addLanguage() {
        List<String> languages = new LinkedList<>(List.of("Italiano", "English"));
        List<JRadioButton> buttons = new LinkedList<>();
        JPanel panel = new JPanel();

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
