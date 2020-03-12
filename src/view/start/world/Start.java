package view.start.world;

import controller.TurnOver;
import model.world.World;
import view.clock.ControlClockImpl;

public class Start implements Runnable {
    
    private final World world;
    
    public Start(World world) {
       this.world = world;
    }

    @Override
    public final void run() {
        new TurnOver().start(world);
        ApplicationFrame f = new ApplicationFrameImpl(world);
        f.show();
        new ControlClockImpl().start(f.getClockView(), f.getWorld(), f.getButton());
    }
}
