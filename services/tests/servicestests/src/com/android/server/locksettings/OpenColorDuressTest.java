package com.android.server.locksettings;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class OpenColorDuressTest {
    @Test
    public void verifierMatchesOnlyExactCredentialAndType() {
        byte[] salt = new byte[16];
        Arrays.fill(salt, (byte) 7);
        byte[] credential = "482916".getBytes(StandardCharsets.US_ASCII);
        byte[] wrong = "482917".getBytes(StandardCharsets.US_ASCII);
        String verifier = OpenColorDuress.createVerifier(3, credential, salt, 50000);
        assertEquals(3, OpenColorDuress.verifierType(verifier));
        assertTrue(OpenColorDuress.matches(verifier, 3, credential));
        assertFalse(OpenColorDuress.matches(verifier, 3, wrong));
        assertFalse(OpenColorDuress.matches(verifier, 4, credential));
        assertFalse(OpenColorDuress.matches(null, 3, credential));
        assertFalse(OpenColorDuress.matches("1.3.1.bad.bad", 3, credential));
        assertFalse(OpenColorDuress.matches(verifier.replace(".50000.", ".50001."), 3,
                credential));
    }

    @Test
    public void trivialCredentialsAreRejected() {
        assertTrue(OpenColorDuress.isTrivial(bytes("111111")));
        assertTrue(OpenColorDuress.isTrivial(bytes("123456")));
        assertTrue(OpenColorDuress.isTrivial(bytes("654321")));
        assertTrue(OpenColorDuress.isTrivial(bytes("121212")));
        assertTrue(OpenColorDuress.isTrivial(bytes("123123")));
        assertTrue(OpenColorDuress.isTrivial(bytes("112233")));
        assertFalse(OpenColorDuress.isTrivial(bytes("482916")));
        assertFalse(OpenColorDuress.isTrivial(bytes("73920184")));
    }

    private static byte[] bytes(String value) {
        return value.getBytes(StandardCharsets.US_ASCII);
    }
}
