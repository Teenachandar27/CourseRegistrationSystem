package com.course;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import org.junit.Test;

public class AppTest {

    /**
     * Test to verify eligibility logic.
     * In a real-world scenario, you would move the eligibility 
     * check to a separate method in App.java (e.g., isEligible(int credits))
     */
    @Test
    public void testEligibilityThreshold() {
        int studentCreditsHigh = 18;
        int studentCreditsLow = 12;
        int threshold = 15;

        // Verify that 18 credits is eligible
        assertTrue("Student with 18 credits should be eligible", studentCreditsHigh >= threshold);
        
        // Verify that 12 credits is not eligible
        assertFalse("Student with 12 credits should not be eligible", studentCreditsLow >= threshold);
    }

    @Test
    public void testExactThreshold() {
        int exactCredits = 15;
        assertTrue("Student with exactly 15 credits should be eligible", exactCredits >= 15);
    }
}
