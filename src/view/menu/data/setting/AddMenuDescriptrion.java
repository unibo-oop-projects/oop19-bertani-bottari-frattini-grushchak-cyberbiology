package view.menu.data.setting;

import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;

import date.LanguageGet;

public class AddMenuDescriptrion extends JPanel implements AddElem {

    /**
     */
    private static final long serialVersionUID = -3347005479021142881L;
    private Dimension panelSize;

    /*public AddMenuDescriptrion(final LanguageGet l, final Dimension size) {
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 0, size.height / 90));
        panelSize = new Dimension(size.width, size.height / 20);
        this.add(text(l.getkeyofbundle("MenuDescription")));
    }*/
    public AddMenuDescriptrion(final LanguageGet l, final Dimension size) {
        panelSize = new Dimension(size.width, size.height / 20);
        this.setPreferredSize(panelSize);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JSeparator());
        panel.add(text(l.getkeyofbundle("MenuDescription")));
        panel.add(new JSeparator());
        panel.add(new JSeparator());
        this.add(panel);
    }

    @Override
    public final void showElem() {
        this.setVisible(true);
    }

    @Override
    public final int getValue() {
        return 0;
    }

    @Override
    public final JPanel getelem() {
        return this;
    }

    /*private JPanel text(final String text) {
        JPanel panel = new JPanel();
        panel.setPreferredSize(panelSize);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JSeparator());
        panel.add(new JLabel(text));
        panel.add(new JSeparator());
        panel.add(new JSeparator());
        return panel;
    }*/
    private JPanel text(final String text) {
        JPanel panel = new JPanel();
        panel.setPreferredSize(panelSize);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, panelSize.height / 10));
        panel.add(new JLabel(text));
        return panel;
    }

}
