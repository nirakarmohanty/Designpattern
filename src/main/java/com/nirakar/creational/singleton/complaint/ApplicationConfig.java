package com.nirakar.creational.singleton.complaint;

public class ApplicationConfig {

    //1. Make the constructor as private
    private ApplicationConfig() {}


    //2. Create a private static instance of the class
    private static volatile ApplicationConfig instance;


    //3. Provide a public static method to get the instance
    public static  ApplicationConfig getInstance() {

        if(instance == null) {

            synchronized (ApplicationConfig.class) {

                if(instance == null) {

                    instance = new ApplicationConfig();

                }

            }

        }

        return instance;

    }
}