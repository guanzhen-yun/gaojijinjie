package com.test.buildermodel.bianzhong;

public class UserTest {
    public User getUser() {
        return new User.UserBuilder("Jack", "wilson")
                .gender("male")
                .age(30)
                .phone("13059679890")
                .build();
    }
}
