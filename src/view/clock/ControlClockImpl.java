package view.clock;

import javax.swing.JLabel;
import javax.swing.JPanel;

import date.DataProgram;
import view.menu.data.setting.AddElem;

public class ControlClockImpl {

    private LogicClock time;
    private int contUpDate = 0;
    private int upDateFrame = new DataProgram().getUpDateView();

    public ControlClockImpl(final AddElem<JPanel, JLabel> clockPanel) {
        this.time = new LogicClockImpl();
        while (contUpDate <= 5) {
            clockPanel.getValue().setText(time.getMinute() + " : " + time.getSecond());
            if (time.getIntSecond() % upDateFrame == 0) {
                /*Aggiornare Wordl*/
                System.out.print("" + contUpDate);
                contUpDate++;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("FINE");
    }

}
