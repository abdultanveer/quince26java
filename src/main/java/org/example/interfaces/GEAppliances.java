package org.example.interfaces;

public class GEAppliances implements SwitchBoardListener{
    @Override
    public void swtichOne() {
        System.out.println("ge led light is on");
    }

    @Override
    public void swtichTwo() {
        System.out.println("ge led tubelight is on");

    }

    @Override
    public void knobOne() {
        System.out.println("ge AC is on");

    }
}
