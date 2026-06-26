package org.example;

public class ExceptionPropogationn {

     static  void checkAge(int age) throws ArithmeticException {
        if (age < 18) {
            throw new ArithmeticException("Not eligible to vote");
        }
        System.out.println("Eligible to vote");
    }

    public static void test(){
         checkAge(13);
    }

    public static void main(String[] args) {

        test();

    }
}



