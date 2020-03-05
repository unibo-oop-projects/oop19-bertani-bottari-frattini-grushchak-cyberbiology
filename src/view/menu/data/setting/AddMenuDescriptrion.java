package view.menu.data.setting;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;

import date.LanguageGet;
import utilities.DimensionComponent;

public class AddMenuDescriptrion extends JPanel implements AddElem<JPanel, Integer> {

    /**
     */
    private static final long serialVersionUID = -3347005479021142881L;

    public AddMenuDescriptrion(final LanguageGet l) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JSeparator());
        panel.add(text(l.getkeyofbundle("MenuDescription")));
        panel.add(new JSeparator());
        panel.add(new JSeparator());
        this.add(panel);
    }

    @Override
    public final Integer getValue() {
        return 0;
    }

    @Override
    public final JPanel getElem() {
        return this;
    }

    private JPanel text(final String text) {
        JPanel panel = new JPanel();
        panel.setPreferredSize(DimensionComponent.MENU_DESCRIPTION_PANEL.getDimension());
        panel.add(new JLabel(text));
        return panel;
    }

}
