package view.menu.data.setting;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextArea;

import date.LanguageGet;

public class AddUpDateView extends JPanel {

    /**
     */
    private static final long serialVersionUID = -3059697665791907178L;
    private LanguageGet l;
    private JFrame menuFrame;

    public AddUpDateView(final LanguageGet l, JFrame menuFrame) {
        this.l = l;
        this.menuFrame = menuFrame;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(text(l.getkeyofbundle("FrequenceUpDateView")));
        this.add(addBox());
        this.add(new JSeparator());
    }

    private JPanel text(final String string) {
        JPanel panel = new JPanel();
        panel.add(new JLabel(string));
        return panel;
    }

    private JPanel addBox() {
        List<Integer> numberFrame = new LinkedList<>(List.of(1, 2, 3, 5, 10, 15));
        JPanel panel = new JPanel();
        List<JCheckBox> checkboxs = new LinkedList<>();

        ActionListener a = (e) -> {
            final JCheckBox cb = (JCheckBox) e.getSource();
            checkboxs.forEach(b -> b.setSelected(false));
            cb.setSelected(true);
        };
        numberFrame.forEach(n -> {
            JCheckBox cb = new JCheckBox("" + n);
            checkboxs.add(cb);
            cb.addActionListener(a);
            panel.add(cb);
        });
        JCheckBox cb = new JCheckBox("altro");
        checkboxs.add(cb);
        cb.addActionListener(e -> {
            checkboxs.forEach(b -> b.setSelected(false));
            cb.setSelected(true);
            tempFrame();
        });
        panel.add(cb);
        return panel;
    }

    private void tempFrame() {
        JFrame temp = new JFrame();
        temp.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        temp.setMinimumSize(new Dimension(menuFrame.getSize().width, menuFrame.getSize().width / 2));
        menuFrame.setEnabled(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JTextArea textArea = new JTextArea(l.getkeyofbundle("Text"));

        panel.add(text(l.getkeyofbundle("NewValueFrame")));
        panel.add(new JSeparator());
        panel.add(text(l.getkeyofbundle("InfoMex1")));
        panel.add(text(l.getkeyofbundle("InfoMex2")));
        panel.add(new JSeparator());
        panel.add(new JPanel().add(textArea));
        panel.add(new JSeparator());
        panel.add(addButtonSelect(textArea, temp));
        temp.add(panel);

        temp.setVisible(true);
    }

    private JPanel addButtonSelect(JTextArea textArea, JFrame temp) {
        JPanel panel = new JPanel();
        JButton select = new JButton(l.getkeyofbundle("ButtonSelect"));
        select.addActionListener(a -> {
            menuFrame.setEnabled(true);
            System.out.println(textArea.getText());
            temp.dispose();
        });
        panel.add(select);
        return panel;
    }
}