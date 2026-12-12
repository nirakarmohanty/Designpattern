package com.nirakar.creational.singleton.complaint.test;

import com.nirakar.creational.singleton.complaint.ApplicationConfig;

public class ApplicationConfigMain {
    public static void main(String[] args) {

        ApplicationConfig config1 = ApplicationConfig.getInstance();

        ApplicationConfig config2 = ApplicationConfig.getInstance();

        if (config1 == config2) {
            System.out.println("Same Object , Both configurations are the same instance.");
        } else {
            System.out.println("Different Object  , Configurations are different instances.");
        }


    }
}
