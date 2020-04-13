package view.start.world;

import controller.clock.ControlClockImpl;
import model.runner.TurnOver;
import model.world.World;
import model.world.WorldImp;

/**
 * Class that launches the application.
 *
 */
public class Start implements Runnable {

    private final World world;
    private final TurnOver t;

    /**
     * Builder who loses the world as a parameter and launches the graphics and iteration of the world.
     * @param world the world to view
     */
    public Start(final World world) {
       super();
       this.world = world;
       t = new TurnOver((WorldImp) world);
    }

    @Override
    public final void run() {
        final ApplicationFrame f = new ApplicationFrameImpl(world);
        f.show();
        new ControlClockImpl(f).start(t);
    }
}
