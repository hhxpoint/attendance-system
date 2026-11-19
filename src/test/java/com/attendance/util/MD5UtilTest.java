package com.attendance.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MD5UtilTest {

    @Test
    void emptyInputReturnsEmpty() {
        assertEquals("", MD5Util.md5(""));
        assertEquals("", MD5Util.md5(null));
    }

    @Test
    void md5Of123456() {
        assertEquals("e10adc3949ba59abbe56e057f20f883e", MD5Util.md5("123456"));
    }

    @Test
    void verifyPassword() {
        assertTrue(MD5Util.verify("123456", "e10adc3949ba59abbe56e057f20f883e"));
        assertFalse(MD5Util.verify("wrong", "e10adc3949ba59abbe56e057f20f883e"));
    }
}
