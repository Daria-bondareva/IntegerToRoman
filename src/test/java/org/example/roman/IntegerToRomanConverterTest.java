package org.example.roman;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntegerToRomanConverterTest {

    @Test
    void test1() {
        assertEquals("I", IntegerToRomanConverter.intToRoman(1));
    }

    @Test
    void test2() {
        assertEquals("II", IntegerToRomanConverter.intToRoman(2));
    }

    @Test
    void test3() {
        assertEquals("III", IntegerToRomanConverter.intToRoman(3));
    }

    @Test
    void test4() {
        assertEquals("IV", IntegerToRomanConverter.intToRoman(4));
    }

    @Test
    void test5() {
        assertEquals("V", IntegerToRomanConverter.intToRoman(5));
    }

    @Test
    void test9() {
        assertEquals("IX", IntegerToRomanConverter.intToRoman(9));
    }

    @Test
    void test10() {
        assertEquals("X", IntegerToRomanConverter.intToRoman(10));
    }

    @Test
    void test14() {
        assertEquals("XIV", IntegerToRomanConverter.intToRoman(14));
    }

    @Test
    void test19() {
        assertEquals("XIX", IntegerToRomanConverter.intToRoman(19));
    }

    @Test
    void test40() {
        assertEquals("XL", IntegerToRomanConverter.intToRoman(40));
    }

    @Test
    void test44() {
        assertEquals("XLIV", IntegerToRomanConverter.intToRoman(44));
    }

    @Test
    void test49() {
        assertEquals("XLIX", IntegerToRomanConverter.intToRoman(49));
    }

    @Test
    void test50() {
        assertEquals("L", IntegerToRomanConverter.intToRoman(50));
    }

    @Test
    void test90() {
        assertEquals("XC", IntegerToRomanConverter.intToRoman(90));
    }

    @Test
    void test99() {
        assertEquals("XCIX", IntegerToRomanConverter.intToRoman(99));
    }

    @Test
    void test400() {
        assertEquals("CD", IntegerToRomanConverter.intToRoman(400));
    }

    @Test
    void test444() {
        assertEquals("CDXLIV", IntegerToRomanConverter.intToRoman(444));
    }

    @Test
    void test500() {
        assertEquals("D", IntegerToRomanConverter.intToRoman(500));
    }

    @Test
    void test900() {
        assertEquals("CM", IntegerToRomanConverter.intToRoman(900));
    }

    @Test
    void test944() {
        assertEquals("CMXLIV", IntegerToRomanConverter.intToRoman(944));
    }

    @Test
    void test1000() {
        assertEquals("M", IntegerToRomanConverter.intToRoman(1000));
    }

    @Test
    void test1987() {
        assertEquals("MCMLXXXVII", IntegerToRomanConverter.intToRoman(1987));
    }

    @Test
    void test2023() {
        assertEquals("MMXXIII", IntegerToRomanConverter.intToRoman(2023));
    }

    @Test
    void test3999() {
        assertEquals("MMMCMXCIX", IntegerToRomanConverter.intToRoman(3999));
    }

    @Test
    void testZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> IntegerToRomanConverter.intToRoman(0));
    }
}
