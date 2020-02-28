package view.menu.data.setting;

import java.awt.Component;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import date.LanguageGet;

public class AddWorldSize extends JPanel implements AddElem {

    /**
     */
    private static final long serialVersionUID = -4009059151616472243L;
    private int count = 0;
    private int value = 15;                                             /*CAMBIARE MAGIC NUMBER CON ENUM*/

    public AddWorldSize(final LanguageGet l) {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JPanel panel = new JPanel();
        panel.add(new JLabel(l.getkeyofbundle("SizeWorld")));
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

    private Component display() {
        final int maxCount = 30;
        final int minCount = 10;
        count = value;
        JPanel panel = new JPanel();
        JLabel text = new JLabel(count + "x" + count);
        JButton dec = new JButton("<");
        JButton inc = new JButton(">");
        dec.addActionListener(a -> {
            if (count > minCount) {
                count--;
                if (!inc.isEnabled()) {
                    inc.setEnabled(true);
                }
            }
            if (count == minCount) {
                dec.setEnabled(false);
            }
            text.setText(count + "x" + count);
            value = count;
        });
        inc.addActionListener(a -> {
            if (count < maxCount) {
                count++;
                if (!dec.isEnabled()) {
                    dec.setEnabled(true);
                }
            }
            if (count == maxCount) {
                inc.setEnabled(false);
            }
            text.setText(count + "x" + count);
            value = count;
        });

        panel.add(dec);
        panel.add(text);
        panel.add(inc);
        return panel;
    }

}
