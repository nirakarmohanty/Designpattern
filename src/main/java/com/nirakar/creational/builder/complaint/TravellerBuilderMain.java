package com.nirakar.creational.builder.complaint;

public class TravellerBuilderMain {

    public static void main(String[] args) {
            Traveller travellerObjectType1 =
                    new Traveller.Builder("John", "Doe", 30, "Male")
                            .setPassportNumber("A1234567")
                            .setNationality("USA")
                            .setGender("Male")
                            .build();
        Traveller travellerObjectType2 = new Traveller.Builder("John", "Doe", 30, "Male")
                .setPassportNumber("A1234567")
                .setNationality("USA")
                .setGender("Male")
                .setEmail("john@gamil.com")
                .setPhoneNumber("1234567890")
                .setSource("New York")
                .setDestination("Los Angeles")
                .build();


    }
}
