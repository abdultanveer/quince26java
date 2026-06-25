package org.example.callbacks;

public class Shwetang implements MobilePhone{
    @Override
    public void onSuccess(int result) {
        System.out.println("result is" + result);
    }
}
