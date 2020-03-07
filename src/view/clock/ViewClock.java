package view.clock;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import utilities.DimensionComponent;
import view.menu.data.setting.AddElem;

public class ViewClock extends JPanel implements AddElem<JPanel, JLabel> {

    /** 
     */
    private static final long serialVersionUID = 4501339558652460035L;
    private JLabel text = new JLabel();

    public ViewClock() {
        JPanel panel = new JPanel();
        TitledBorder titleBorder = new TitledBorder("Time: ");
        panel.setLayout(new BorderLayout());
        panel.setBorder(titleBorder);
        panel.add(setJLabel(), BorderLayout.CENTER);
        panel.setPreferredSize(DimensionComponent.CLOCK_DISPLAY.getDimension());
        this.add(panel);
    }

    private JPanel setJLabel() {
        JPanel panel = new JPanel();
        text.setFont(new Font("Agency FB", Font.PLAIN, 24));
        panel.add(text);
        return panel;
    }

    @Override
    public final JPanel getElem() {
        return this;
    }

    @Override
    public final JLabel getValue() {
        return text;
    }

}
