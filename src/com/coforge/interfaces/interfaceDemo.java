package com.coforge.interfaces;
 
interface FirstInterface {
    void myMethod();
}
 
interface SecondInterface {
    void myOtherMethod();
}
 
public class interfaceDemo implements FirstInterface, SecondInterface {
 
    @Override
    public void myMethod() {
        System.out.println("Enter some text...");
    }
 
    @Override
    public void myOtherMethod() {
        System.out.println("Enter some other text...");
    }
 
    public static void main(String[] args) {
    	interfaceDemo myObj = new interfaceDemo();
        myObj.myMethod();
        myObj.myOtherMethod();
    }
}

























