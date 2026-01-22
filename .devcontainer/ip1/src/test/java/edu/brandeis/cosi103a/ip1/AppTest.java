package edu.brandeis.cosi103a.ip1;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Random;
import java.util.Scanner;

public class AppTest {

    @Test
    public void testTakeTurnReturnsValidDieValue() {
        // Scanner always answers "n" so no re-rolls
        Scanner scan = new Scanner("n\n");
        Random rand = new Random();

        int result = App.takeTurn(scan, rand, 1);

        assertTrue("Returned value out of range", result >= 1 && result <= 6);

        scan.close();
    }
}
