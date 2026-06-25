package org.example.callbacks;

public class DemoCallbacks {
    public static void main(String[] args) {
        CallBack callBack = new CallBack();
        int result = callBack.maniMul(10,20);
        System.out.println(result+"");
        MobilePhone myPhnno  = new Shwetang();
new Thread() {
    @Override
    public void run() {
        super.run();
        callBack.shwetangMul(20,30,myPhnno);
    }

}.start();
       // System.out.println(res+"");
        System.out.println("rest of the code will continue executing");

    }
}
