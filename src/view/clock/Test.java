package view.clock;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import utilities.DimensionComponent;
import view.menu.data.setting.AddElem;

public class Test {

    public static void main(String[] args) {
       JFrame f = new JFrame();
       AddElem<JPanel, JLabel> v = new ViewClock();
       f.add(v.getElem());
       f.setVisible(true);
       f.setSize(DimensionComponent.CLOCK_DISPLAY.getDimension());
       new ControlClockImpl(v);
    }

}
