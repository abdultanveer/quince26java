package org.example.interfaces;

public class HavellsAppliance implements SwitchBoardListener{
    @Override
    public void swtichOne() {
        System.out.println("havells incanndescent  light is on");
    }

    @Override
    public void swtichTwo() {
        System.out.println("havells tubelight  light is on");

    }

    @Override
    public void knobOne() {
        System.out.println("havells ffan is on");
    }
}
