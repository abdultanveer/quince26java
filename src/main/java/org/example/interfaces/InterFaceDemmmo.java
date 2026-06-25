package org.example.interfaces;

public class InterFaceDemmmo {
    public static void main(String[] args) {
        SwitchBoardListener sbl = new GEAppliances();
                //new HavellsAppliance(); //wiring
        //click the buttons/switches - caller
        sbl.swtichOne();
        sbl.swtichTwo();
        sbl.knobOne();
    }
}
