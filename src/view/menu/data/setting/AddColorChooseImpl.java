package view.menu.data.setting;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import date.LanguageGet;
import model.properties.defaultdata.CellsDefaultDataEnum;

public class AddColorChooseImpl extends JFrame implements AddColorChoose {
    /**
     * 
     */
    private static final long serialVersionUID = -7335472278869528332L;
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final Dimension BUTTON_SIZE = new Dimension(SCREEN_SIZE.height / 30, SCREEN_SIZE.height / 30);
    private Dimension frameSize = SCREEN_SIZE;
    private JButton checkButton = new JButton();
    private LanguageGet l;


    public AddColorChooseImpl(final LanguageGet l) {
        this.l = l;
        this.setLocationRelativeTo(null);
        //this.setResizable(false);
        this.setTitle(l.getkeyofbundle("TitleColor"));

        this.getContentPane().add(BorderLayout.CENTER, checkButton());
        this.setSize(frameSize);
    }



    @Override
    public final void showElem() {
        this.setVisible(true);
    }

    @Override
    public final JFrame getelem() {
        return this;
    }

    private JPanel colorButton() {
        final int range = 25;
        final int numberColor = CellsDefaultDataEnum.COLOR_HSB_RANGE.getData().getMaximumValue() / range;

        //Dimension panelSize = new Dimension(BUTTON_SIZE.width * numberColor,  BUTTON_SIZE.height * 2);

        List<Float> hue = Stream.iterate(CellsDefaultDataEnum.COLOR_HSB_RANGE.getData().getMinimumValue(), h -> h + range)
                .limit(numberColor).map(h -> (float) h / CellsDefaultDataEnum.COLOR_HSB_RANGE.getData().getMaximumValue())
                .collect(Collectors.toList());
        List<JButton> buttons = new LinkedList<>();

        //JPanel panel = new JPanel(new GridLayout(row, col, BUTTON_SIZE.width / 10, BUTTON_SIZE.height / 10));
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        //panel.setPreferredSize(panelSize);
        //panel.setSize(panelSize);
        hue.forEach(h -> {
            JButton jb = new JButton();
            jb.setPreferredSize(BUTTON_SIZE);
            jb.setSize(BUTTON_SIZE);
            jb.setBackground(Color.getHSBColor(h, 1, 1));
            jb.setMaximumSize(BUTTON_SIZE);
            jb.setMinimumSize(BUTTON_SIZE);
            jb.setBackground(Color.getHSBColor(h, 1, 1));
            buttons.add(jb);
            panel.add(jb);
        });
        return panel;
    }

    private JPanel checkButton() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(colorButton());
        panel.add(message());
        JButton confirmBotton = new JButton(l.getkeyofbundle("ButtonConfirmd"));
        confirmBotton.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(confirmBotton);
        frameSize = panel.getPreferredSize();

        return panel;
    }

    private JPanel message() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(BorderLayout.CENTER, new JLabel(l.getkeyofbundle("ConfirmdMex")));
        checkButton.setEnabled(false);
        panel.add(checkButton);
        return panel;
    }

}
