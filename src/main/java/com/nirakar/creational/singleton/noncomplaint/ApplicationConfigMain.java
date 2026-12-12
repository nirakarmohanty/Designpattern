package com.nirakar.creational.singleton.noncomplaint;
/**
 * This class demonstrates the usage of the ApplicationConfig class.
 * It creates multiple instances of ApplicationConfig and compares them.
 */
public class ApplicationConfigMain {

    public static void main(String[] args) {

        ApplicationConfig config1 = new ApplicationConfig();

        ApplicationConfig config2 = new ApplicationConfig();

        System.out.println("Config1 : " + config1  +"\n" + "Config2 : " + config2);


        if (config1 == config2) {
            System.out.println("Same Object , Both configurations are the same instance.");
        } else {
            System.out.println("Different Object  , Configurations are different instances.");
        }

    }
}
