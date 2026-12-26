package com.nirakar.creational.builder.noncomplaint;

public class TravellerNonComplaint {

    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String passportNumber;
    private String nationality;
    private String email;
    private String phoneNumber;
    private String source;
    private String destination;
    private String travelClass;
    private String seatPreference;
    private String mealPreference;

    // Create a constructor for the TravellerNonComplaint class with all fields
    public TravellerNonComplaint(String firstName, String lastName, int age, String gender,
                                 String passportNumber, String nationality, String email,
                                 String phoneNumber, String source, String destination,
                                 String travelClass, String seatPreference,String mealPreference) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.passportNumber = passportNumber;
        this.nationality = nationality;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.source = source;
        this.destination = destination;
        this.travelClass = travelClass;
        this.seatPreference = seatPreference;
        this.mealPreference = mealPreference;
    }

    //Create a constructor for the TravellerNonComplaint class with essential fields
    public TravellerNonComplaint(String firstName, String lastName, String passportNumber,
                                 String nationality, String source, String destination) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passportNumber = passportNumber;
        this.nationality = nationality;
        this.source = source;
        this.destination = destination;
    }

    //Create one constructor , firstname , lastname , passportnumber , nationality , source , destination
    public TravellerNonComplaint(String firstName, String lastName, String passportNumber,
                                 String nationality, String source, String destination, String travelClass, String seatPreference) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passportNumber = passportNumber;
        this.nationality = nationality;
        this.source = source;
        this.destination = destination;
        this.travelClass = travelClass;
        this.seatPreference = seatPreference;
    }

    public TravellerNonComplaint( String passportNumber,String firstName,String lastName,String nationality,String mealPreference){
        this.nationality = nationality;
        this.firstName = firstName;
        this.lastName = lastName;
        this.passportNumber = passportNumber;
        this.mealPreference = mealPreference;
    }


}
