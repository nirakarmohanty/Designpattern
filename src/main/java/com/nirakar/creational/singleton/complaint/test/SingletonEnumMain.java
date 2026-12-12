package com.nirakar.creational.singleton.complaint.test;

import com.nirakar.creational.singleton.complaint.SingletonEnum;

public class SingletonEnumMain {
    public static void main(String[] args) {

        SingletonEnum singletonEnum1 = SingletonEnum.INSTANCE;

        SingletonEnum singletonEnum2 = SingletonEnum.INSTANCE;

        if(singletonEnum1 == singletonEnum2) {
            System.out.println("Same Object , Both configurations are the same instance.");
        } else {
            System.out.println("Different Object  , Configurations are different instances.");
        }

    }
}
