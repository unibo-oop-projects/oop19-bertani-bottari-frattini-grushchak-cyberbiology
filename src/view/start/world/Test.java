package view.start.world;

import view.clock.ControlClockImpl;

public class Test {

    public static void main(final String[] args) {
        ApplicationFrame f = new ApplicationFrameImpl();
        f.show();
        new ControlClockImpl().start(f.getClockView(), f.getWorld(), f.getButton());
        System.out.println("controlTEST");
    }
}
