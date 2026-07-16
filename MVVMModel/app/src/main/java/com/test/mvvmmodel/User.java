package com.test.mvvmmodel;

public class User {

    public User(String firstName, String lastName, boolean isFriend) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.isFriend = isFriend;
    }

    public String getFirstName() {
        return firstName;
    }

//    public String firstName() {  也可以访问到
//        return firstName;
//    }

    public String getLastName() {
        return lastName;
    }

    private final String firstName;
    private final String lastName;
    private final boolean isFriend;

    public boolean isFriend() {
        return isFriend;
    }
}
