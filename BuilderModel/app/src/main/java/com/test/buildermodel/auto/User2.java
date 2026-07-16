package com.test.buildermodel.auto;

public class User2 {
    private final String mFirstName;
    private final String mLastName;
    private final String mGender;
    private final int mAge;
    private final String mPhoneNo;

    private User2(Builder builder) {
        mFirstName = builder.mFirstName;
        mLastName = builder.mLastName;
        mGender = builder.mGender;
        mAge = builder.mAge;
        mPhoneNo = builder.mPhoneNo;
    }

    public static final class Builder {
        private String mFirstName;
        private String mLastName;
        private String mGender;
        private int mAge;
        private String mPhoneNo;

        public Builder() {
        }

        public Builder firstName(String val) {
            mFirstName = val;
            return this;
        }

        public Builder lastName(String val) {
            mLastName = val;
            return this;
        }

        public Builder gender(String val) {
            mGender = val;
            return this;
        }

        public Builder age(int val) {
            mAge = val;
            return this;
        }

        public Builder phoneNo(String val) {
            mPhoneNo = val;
            return this;
        }

        public User2 build() {
            return new User2(this);
        }
    }
}
