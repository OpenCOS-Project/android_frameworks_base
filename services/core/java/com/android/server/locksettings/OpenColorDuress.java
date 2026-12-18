package com.android.server.locksettings;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

final class OpenColorDuress {
    static final int ITERATIONS = 200000;
    private static final int MIN_ITERATIONS = 50000;
    private static final int MAX_ITERATIONS = 2000000;
    private static final int SALT_BYTES = 16;
    private static final int HASH_BYTES = 32;
    private static final SecureRandom RANDOM = new SecureRandom();

    private OpenColorDuress() {
    }

    static String createVerifier(int credentialType, byte[] credential) {
        byte[] salt = new byte[SALT_BYTES];
        RANDOM.nextBytes(salt);
        return createVerifier(credentialType, credential, salt, ITERATIONS);
    }

    static String createVerifier(int credentialType, byte[] credential, byte[] salt,
            int iterations) {
        byte[] hash = derive(credential, salt, iterations);
        try {
            return "1." + credentialType + "." + iterations + "."
                    + Base64.getEncoder().withoutPadding().encodeToString(salt) + "."
                    + Base64.getEncoder().withoutPadding().encodeToString(hash);
        } finally {
            Arrays.fill(hash, (byte) 0);
        }
    }

    static int verifierType(String encoded) {
        Parsed parsed = parse(encoded);
        return parsed == null ? Integer.MIN_VALUE : parsed.type;
    }

    static boolean matches(String encoded, int credentialType, byte[] credential) {
        Parsed parsed = parse(encoded);
        if (parsed == null || parsed.type != credentialType || credential == null) {
            return false;
        }
        byte[] derived = null;
        try {
            derived = derive(credential, parsed.salt, parsed.iterations);
            return MessageDigest.isEqual(derived, parsed.hash);
        } catch (RuntimeException e) {
            return false;
        } finally {
            if (derived != null) {
                Arrays.fill(derived, (byte) 0);
            }
            Arrays.fill(parsed.salt, (byte) 0);
            Arrays.fill(parsed.hash, (byte) 0);
        }
    }

    static boolean isTrivial(byte[] credential) {
        if (credential == null || credential.length == 0) {
            return true;
        }
        boolean allSame = true;
        boolean ascending = true;
        boolean descending = true;
        for (int i = 1; i < credential.length; i++) {
            if (credential[i] != credential[0]) {
                allSame = false;
            }
            if (credential[i] != credential[i - 1] + 1) {
                ascending = false;
            }
            if (credential[i] != credential[i - 1] - 1) {
                descending = false;
            }
        }
        if (allSame || ascending || descending) {
            return true;
        }
        for (int period = 1; period <= 3; period++) {
            if (credential.length < period * 2) {
                continue;
            }
            boolean repeating = true;
            for (int i = period; i < credential.length; i++) {
                if (credential[i] != credential[i % period]) {
                    repeating = false;
                    break;
                }
            }
            if (repeating) {
                return true;
            }
        }
        return equalsAscii(credential, "112233") || equalsAscii(credential, "123321")
                || equalsAscii(credential, "111222") || equalsAscii(credential, "121212");
    }

    private static boolean equalsAscii(byte[] credential, String value) {
        if (credential.length != value.length()) {
            return false;
        }
        int diff = 0;
        for (int i = 0; i < credential.length; i++) {
            diff |= credential[i] ^ (byte) value.charAt(i);
        }
        return diff == 0;
    }

    private static Parsed parse(String encoded) {
        if (encoded == null) {
            return null;
        }
        String[] parts = encoded.split("\\.", -1);
        if (parts.length != 5 || !"1".equals(parts[0])) {
            return null;
        }
        try {
            int type = Integer.parseInt(parts[1]);
            int iterations = Integer.parseInt(parts[2]);
            if (iterations < MIN_ITERATIONS || iterations > MAX_ITERATIONS) {
                return null;
            }
            byte[] salt = Base64.getDecoder().decode(parts[3]);
            byte[] hash = Base64.getDecoder().decode(parts[4]);
            if (salt.length != SALT_BYTES || hash.length != HASH_BYTES) {
                Arrays.fill(salt, (byte) 0);
                Arrays.fill(hash, (byte) 0);
                return null;
            }
            return new Parsed(type, iterations, salt, hash);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static byte[] derive(byte[] credential, byte[] salt, int iterations) {
        char[] chars = new char[credential.length];
        for (int i = 0; i < credential.length; i++) {
            chars[i] = (char) (credential[i] & 0xff);
        }
        PBEKeySpec spec = new PBEKeySpec(chars, salt, iterations, HASH_BYTES * 8);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException(e);
        } finally {
            spec.clearPassword();
            Arrays.fill(chars, '\0');
        }
    }

    private static final class Parsed {
        final int type;
        final int iterations;
        final byte[] salt;
        final byte[] hash;

        Parsed(int type, int iterations, byte[] salt, byte[] hash) {
            this.type = type;
            this.iterations = iterations;
            this.salt = salt;
            this.hash = hash;
        }
    }
}
