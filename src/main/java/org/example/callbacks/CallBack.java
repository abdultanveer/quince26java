package org.example.callbacks;

public class CallBack {

    public  int maniMul(int a, int b){

        return  a * b;
    }

    public  void shwetangMul(int a, int b, MobilePhone myPhnno){

        try {
            Thread.sleep(1000);

            myPhnno.onSuccess(a*b);
          int f =  addition(a,b);
            throw new NullPointerException("demo");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    int addition(int c, int d){
        d++;
        return c + d;
    }
}
