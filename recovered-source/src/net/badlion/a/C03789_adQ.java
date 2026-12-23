/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class C03789_adQ {
    private static final SecureRandom aXc = new SecureRandom();

    public static String auu() {
        return new BigInteger(130, aXc).toString(32);
    }

    public static String fF(String string) {
        try {
            byte[] byArray = C03789_adQ.x(string, "SHA-1");
            return new BigInteger(byArray).toString(16);
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new IllegalArgumentException(noSuchAlgorithmException);
        }
    }

    private static byte[] x(String string, String string2) {
        MessageDigest messageDigest = MessageDigest.getInstance(string2);
        byte[] byArray = string.getBytes(StandardCharsets.UTF_8);
        return messageDigest.digest(byArray);
    }
}

