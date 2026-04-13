package com.course;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Course Registration System ---");
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        List<String> subjects = new ArrayList<>();
        int totalCredits = 0;

        // Simple loop for 3 subjects (can be adjusted)
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter Subject " + i + " Name: ");
            subjects.add(scanner.nextLine());
            System.out.print("Enter Credit for Subject " + i + ": ");
            totalCredits += Integer.parseInt(scanner.nextLine());
        }

        // Display Results
        System.out.println("\n--- Registration Summary ---");
        System.out.println("Student: " + name + " (ID: " + id + ")");
        System.out.println("Registered Subjects: " + String.join(", ", subjects));
        System.out.println("Total Credits: " + totalCredits);

        // Eligibility Check
        if (totalCredits >= 15) {
            System.out.println("Status: ELIGIBLE");
        } else {
            System.out.println("Status: NOT ELIGIBLE (Minimum 15 credits required)");
        }
        
        scanner.close();
    }
}