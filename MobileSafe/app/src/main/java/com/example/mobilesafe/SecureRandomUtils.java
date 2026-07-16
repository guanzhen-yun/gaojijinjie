package com.example.mobilesafe;

import java.security.SecureRandom;

public class SecureRandomUtils {
    void random() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] b = new byte[]{2,5,7,4};
        secureRandom.setSeed(b);
    }
}
