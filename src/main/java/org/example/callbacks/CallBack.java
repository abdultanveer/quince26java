package org.example.callbacks;

public class CallBack {

    public  int maniMul(int a, int b){
        return  a * b;
    }

    public  void shwetangMul(int a, int b, MobilePhone myPhnno){
        try {
            Thread.sleep(5000);
            myPhnno.onSuccess(a*b);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
