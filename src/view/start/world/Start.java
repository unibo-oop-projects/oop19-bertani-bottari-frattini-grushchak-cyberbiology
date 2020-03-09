package view.start.world;

import view.clock.ControlClockImpl;

public class Start {
    
    public static void run() {
        ApplicationFrame f = new ApplicationFrameImpl();
        f.show();
        new ControlClockImpl().start(f.getClockView(), f.getWorld(), f.getButton());
    }
}
