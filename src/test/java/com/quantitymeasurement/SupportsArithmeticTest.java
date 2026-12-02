/*
 * Class Name  : SupportsArithmeticTest
 * Description : Tests the SupportsArithmetic functional interface contract.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SupportsArithmeticTest {

    // Verifies lambda implementations and default arithmetic support constant.
    @Test
    void testFunctionalInterfaceImplementations() {
        SupportsArithmetic supported = () -> true;
        SupportsArithmetic unsupported = () -> false;

        assertTrue(supported.isSupported());
        assertFalse(unsupported.isSupported());
        assertTrue(IMeasurable.DEFAULT_ARITHMETIC_SUPPORT.isSupported());
    }
}
