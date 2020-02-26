package view.menu.data.setting;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSeparator;

import date.LanguageGet;
import date.LanguageImpl;

public class DataMenuImpl extends JFrame implements DataMenu {
    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private final Dimension frameSize = new Dimension(screenSize.width / 5, screenSize.height / 2);
    private LanguageGet l = new LanguageImpl();;

    public DataMenuImpl() {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(frameSize);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        panel.add(new JSeparator());
        panel.add(new AddMenuDescriptrion(l, this.getSize()));
        panel.add(new AddSlider(l.getkeyofbundle("MaxEnergy"), 1, 100));
        panel.add(new AddSlider(l.getkeyofbundle("MaxSunLight"), 1, 100));
        panel.add(new JSeparator());
        panel.add(startButton());

        this.setVisible(true);
    }


    private JPanel startButton() {
        JPanel panel = new JPanel();
        JButton jb = new JButton(l.getkeyofbundle("Button"));
        jb.addActionListener(a -> {
                                                        /*SALVARE TUTTI I DATI SETTATI*/
            this.dispose();
                                                        /*FAR PARTIRE WORDL*/
        });
        panel.add(jb);
        return panel;
    }


    @Override
    public final void showDataMenu() {
        this.setVisible(true);
    }

}
