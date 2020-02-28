package view.menu.data.setting;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import color.filter.ColorfilterList;
import color.filter.ColorfilterListImpl;
import color.filter.Filters;
import date.LanguageGet;

public class AddFilterColor extends JPanel implements AddElem {

    /**
     */
    private static final long serialVersionUID = 2751971486480470019L;
    private int value = Filters.AGE.getValue();
    private ColorfilterList list = new ColorfilterListImpl();
    private LanguageGet l;

    public AddFilterColor(final LanguageGet l) {
        this.l = l;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(text(l.getkeyofbundle("Colorfilter")));
        this.add(colorfilter());
    }

    @Override
    public final void showElem() {
        this.setVisible(true);
    }

    @Override
    public final JPanel getelem() {
        return this;
    }

    @Override
    public final int getValue() {
        return value;
    }

    private JPanel colorfilter() {
        final JPanel panel = new JPanel();
        JComboBox<String> combo = new JComboBox<>();
        list.getList().forEach(filter -> combo.addItem(filter.getName()));
        panel.add(combo);
        combo.addActionListener(new ActionListener() {
            public void actionPerformed(final ActionEvent event) {
                String selected = (String) combo.getSelectedItem();
                System.out.println("Selected Item  = " + selected + list.getValue(selected));
                if (list.getValue(selected) == Filters.AGE.getValue()) {
                    System.out.println("uguale");
                    colorChoose();
                }
            }
        });
        return panel;
    }

    private void colorChoose() {
        AddColorChoose colorFrame = new AddColorChooseImpl(l);
        colorFrame.showElem();
    }

    private JPanel text(final String string) {
        final JPanel textpanel = new JPanel();
        textpanel.setLayout(new BoxLayout(textpanel, BoxLayout.X_AXIS));
        textpanel.add(new JLabel(string));

        return textpanel;
    }


}
