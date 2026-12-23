package com.scy.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StringEscapeUtilTest {

    @Test
    void escapeAndUnescapeJava() {
        String value = "a/b\n\"c\"";
        String escaped = "a/b\\n\\\"c\\\"";
        assertEquals(escaped, StringEscapeUtil.escapeJava(value));
        assertEquals(value, StringEscapeUtil.unescapeJava(escaped));
    }

    @Test
    void escapeAndUnescapeJson() {
        String value = "a/b\n\"c\"";
        String escaped = "a\\/b\\n\\\"c\\\"";
        assertEquals(escaped, StringEscapeUtil.escapeJson(value));
        assertEquals(value, StringEscapeUtil.unescapeJson(escaped));
    }

    @Test
    void preserveNull() {
        assertNull(StringEscapeUtil.escapeJava(null));
        assertNull(StringEscapeUtil.unescapeJava(null));
        assertNull(StringEscapeUtil.escapeJson(null));
        assertNull(StringEscapeUtil.unescapeJson(null));
    }
}
