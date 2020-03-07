package view.start.world;

import javax.swing.JFrame;

import utilities.DimensionComponent;

public class Test {

    public static void main(final String[] args) {
        /*JFrame f = new JFrame();
        f.setSize(DimensionComponent.WORLD_FRAME.getDimension());
        f.add(new ViewWorldImpl());
        f.setVisible(true);
        */
        ApplicationFrame f = new ApplicationFrameImpl();
        //f.show();
    }
}
