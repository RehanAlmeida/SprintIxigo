package com.utils;

import java.util.Scanner;

/**
 * OtpReader - Utility to get OTP from console
 * Adapted from working Cucumber project
 */
public class OtpReader {

    /**
     * Get OTP from console input
     * User will manually enter the OTP received via SMS
     */
    public static String getOtpFromConsole() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║     OTP VERIFICATION REQUIRED         ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.print("👉 Please enter OTP manually: ");
        String otp = scanner.nextLine().trim();
        System.out.println("✓ OTP received: " + otp);
        return otp;
        // Note: Scanner not closed to avoid System.in closure
    }
}