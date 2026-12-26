package com.nirakar.creational.builder.complaint;

public class Traveller {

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

    // Create a private constructor for the Traveller class that takes a Builder object as a parameter
    private Traveller(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.gender = builder.gender;
        this.passportNumber = builder.passportNumber;
        this.nationality = builder.nationality;
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.source = builder.source;
        this.destination = builder.destination;
        this.travelClass = builder.travelClass;
        this.seatPreference = builder.seatPreference;
    }



    // Create a static inner Builder class
    public static class Builder {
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


       // Create a default constructor for the Builder class
        public Builder() {
        }
        //Create a constructor for the Builder class with essential fields
        public Builder(String firstName, String lastName, int age, String gender) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.age = age;
            this.gender = gender;
        }
        public Builder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public Builder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public Builder setAge(int age) {
            this.age = age;
            return this;
        }
        public Builder setGender(String gender) {
            this.gender = gender;
            return this;
        }

        public Builder setPassportNumber(String passportNumber) {
            this.passportNumber = passportNumber;
            return this;
        }
        public Builder setNationality(String nationality) {
            this.nationality = nationality;
            return this;
        }
        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }
        public Builder setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public Builder setSource(String source) {
            this.source = source;
            return this;
        }
        public Builder setDestination(String destination) {
            this.destination = destination;
            return this;
        }
        public Traveller build() {
            return new Traveller(this);
        }
    }

}
