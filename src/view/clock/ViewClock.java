package view.clock;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import view.menu.data.setting.AddElem;

public class ViewClock extends JPanel implements AddElem<JPanel, JLabel> {

    /** 
     */
    private static final long serialVersionUID = 4501339558652460035L;
    private JLabel text = new JLabel();

    public ViewClock() {
        TitledBorder titleBorder = new TitledBorder("Time: ");
        this.setLayout(new BorderLayout());
        this.add(setJLabel(), BorderLayout.CENTER);
        this.setBorder(titleBorder);
    }

    private JPanel setJLabel() {
        JPanel panel = new JPanel();
        text.setFont(new Font("Agency FB", Font.PLAIN, 24));
        panel.add(text);
        //text.setAlignmentY(CENTER_ALIGNMENT);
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
