package view.clock;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import date.LanguageGet;
import date.LanguageImpl;
import utilities.DimensionComponent;
import view.menu.data.setting.AddElem;

public class ViewClock extends JPanel implements AddElem<JPanel, JLabel> {

    /** 
     */
    private static final long serialVersionUID = 4501339558652460035L;
    private JLabel text = new JLabel();
    private LanguageGet l = new LanguageImpl();

    public ViewClock() {
        JPanel panel = new JPanel();
        TitledBorder titleBorder = new TitledBorder(l.getkeyofbundle("Time"));
        panel.setPreferredSize(DimensionComponent.CLOCK_DISPLAY.getDimension());
        panel.setBorder(titleBorder);
        panel.add(setJLabel(), BorderLayout.CENTER);
        this.add(panel);
    }

    @Override
    public final JPanel getElem() {
        return this;
    }

    @Override
    public final JLabel getValue() {
        return text;
    }

    private JPanel setJLabel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        text.setFont(new Font("Agency FB", Font.PLAIN, sizeText()));
        System.out.print(text.getFont().getSize());
        panel.add(text);
        return panel;
    }

    private int sizeText() {
        return DimensionComponent.CLOCK_DISPLAY.getDimension().width / 5;
    }

}
