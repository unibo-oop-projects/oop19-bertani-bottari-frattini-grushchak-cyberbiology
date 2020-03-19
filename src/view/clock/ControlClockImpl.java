package view.clock;

import javax.swing.JLabel;

import controller.TurnOver;
import data.DataProgramImpl;
import view.menu.data.setting.AddElemValue;
import view.start.world.UpdateWorld;

public class ControlClockImpl implements ControlClock {

    private static LogicClock time;
    private static int upDateFrame = new DataProgramImpl().getUpDateView();

    public final void start(final AddElemValue<JLabel> clockPanel, final UpdateWorld viewWorld,
            final AddElemValue<Boolean> stop, final TurnOver t) {
        time = new LogicClockImpl();
        while (stop.getValue()) {
            clockPanel.getValue().setText(time.getMinute() + " : " + time.getSecond());
            if (time.getIntSecond() % upDateFrame == 0) {
                t.start();
                updateView(viewWorld);
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateView(final UpdateWorld viewWorld) {
        viewWorld.updateStatus();
    }

}
