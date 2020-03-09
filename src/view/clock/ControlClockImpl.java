package view.clock;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import date.DataProgram;
import view.menu.data.setting.AddElem;
import view.start.world.ApplicationFrame;
import view.start.world.ApplicationFrameImpl;
import view.start.world.ViewWorld;

public class ControlClockImpl implements ControlClock {

    private static LogicClock time;
    private static int upDateFrame = new DataProgram().getUpDateView();

    public final void start(final AddElem<JPanel, JLabel> clockPanel, final ViewWorld viewWorld, final AddElem<JButton, Boolean> stop) {
        ApplicationFrame startFrame = new ApplicationFrameImpl();
        time = new LogicClockImpl();
        while (stop.getValue()) {
            System.out.println("controlIN");
            clockPanel.getValue().setText(time.getMinute() + " : " + time.getSecond());
            if (time.getIntSecond() % upDateFrame == 0) {
                updateView(viewWorld);
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("FINE");
    }

    private static void updateView(final ViewWorld viewWorld) {
        viewWorld.updateStatus();
        System.out.print("" + viewWorld.getCoutUpDate());
    }

}
