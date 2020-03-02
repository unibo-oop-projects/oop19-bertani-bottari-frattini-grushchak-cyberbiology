package view.menu.data.setting;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import date.LanguageGet;
import model.properties.defaultdata.DefaultDataContainer;
import model.properties.defaultdata.WorldDefaultDataEnum;

public class AddWorldSize extends JPanel implements AddElem {

    /**
     */
    private static final long serialVersionUID = -4009059151616472243L;
    private int value;
    private DefaultDataContainer data;

    public AddWorldSize(final String description, final DefaultDataContainer data) {
        this.value = data.getDafaultValue();
        this.data = data;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JPanel panel = new JPanel();
        panel.add(new JLabel(description));
        this.add(panel);
        this.add(display());
        this.add(new JSeparator());
    }

    @Override
    public final void showElem() {
        this.setVisible(true);
    }

    @Override
    public final int getValue() {
        return value;
    }

    @Override
    public final JPanel getelem() {
        return this;
    }

    private JPanel display() {
        JPanel panel = new JPanel();
        JLabel text = new JLabel("" + value);
        JButton dec = new JButton("<");
        JButton inc = new JButton(">");
        dec.addActionListener(a -> {
            if (value > data.getMinimumValue()) {
                value--;
                if (!inc.isEnabled()) {
                    inc.setEnabled(true);
                }
            }
            if (value == data.getMinimumValue()) {
                dec.setEnabled(false);
            }
            text.setText("" + value);
        });
        inc.addActionListener(a -> {
            if (value < data.getMaximumValue()) {
                value++;
                if (!dec.isEnabled()) {
                    dec.setEnabled(true);
                }
            }
            if (value == data.getDafaultValue()) {
                inc.setEnabled(false);
            }
            text.setText("" + value);
        });

        panel.add(dec);
        panel.add(text);
        panel.add(inc);
        return panel;
    }

}
