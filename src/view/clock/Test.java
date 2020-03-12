package view.clock;

import view.start.world.Start;

public class Test {

    public static void main(final String[] args) {
       Thread t = new Thread(new Start());
       t.run();
    }

}
