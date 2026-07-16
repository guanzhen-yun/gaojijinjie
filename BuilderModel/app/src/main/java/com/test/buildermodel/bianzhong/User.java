package com.test.buildermodel.bianzhong;

public class User {
    private final String mFirstName;
    private final String mLastName;
    private final String mGender;
    private final int mAge;
    private final String mPhoneNo;

    private User(UserBuilder builder) {
        mFirstName = builder.firstName;
        mLastName = builder.lastName;
        mGender = builder.gender;
        mAge = builder.age;
        mPhoneNo = builder.phoneNo;
    }

    public String getFirstName() {
        return mFirstName;
    }

    public String getLastName() {
        return mLastName;
    }

    public String getGender() {
        return mGender;
    }

    public int getAge() {
        return mAge;
    }

    public String getPhoneNo() {
        return mPhoneNo;
    }

    public static class UserBuilder {
        private final String firstName;//必选
        private final String lastName;//必选
        private String gender;//可选
        private int age;
        private String phoneNo;

        public UserBuilder(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public UserBuilder gender(String gender) {
            this.gender = gender;
            return this;
        }

        public UserBuilder age(int age) {
            this.age = age;
            return this;
        }

        public UserBuilder phone(String phone) {
            this.phoneNo = phone;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

}
