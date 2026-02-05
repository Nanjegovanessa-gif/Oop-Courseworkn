package com.mycompany.courseworkq;

import java.util.Scanner;

public class CourseworkQ {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Counters for the final summary
        int g1 = 0, g2 = 0, g3 = 0, g4 = 0, g5 = 0, g6 = 0, g7 = 0, g8 = 0, g9 = 0;
        int count = 1;

        // Requirement: Process scores for five (5) students using a while loop
        while (count <= 5) {
            System.out.println("\n--- Student " + count + " ---");
            System.out.print("Enter student's score (0-100): ");
            int score = scanner.nextInt();

            // Validate input
            if (score < 0 || score > 100) {
                System.out.println("Invalid score! Please enter a score between 0 and 100.");
                continue; // Skip the rest of the loop and ask again
            } else {
                String grade;
                String remark;

                // Determine grade and remark using your if-else-if statements
                if (score >= 80 && score <= 100) {
                    grade = "1"; remark = "D1"; g1++;
                } else if (score >= 75 && score <= 79) {
                    grade = "2"; remark = "D2"; g2++;
                } else if (score >= 66 && score <= 74) {
                    grade = "3"; remark = "C3"; g3++;
                } else if (score >= 60 && score <= 65) {
                    grade = "4"; remark = "C4"; g4++;
                } else if (score >= 50 && score <= 59) {
                    grade = "5"; remark = "C5"; g5++;
                } else if (score >= 45 && score <= 49) {
                    grade = "6"; remark = "C6"; g6++;
                } else if (score >= 35 && score <= 44) {
                    grade = "7"; remark = "P7"; g7++;
                } else if (score >= 30 && score <= 34) {
                    grade = "8"; remark = "P8"; g8++;
                } else {
                    grade = "9"; remark = "F"; g9++;
                }

                // Display individual results
                System.out.println("===== STUDENT GRADE REPORT =====");
                System.out.println("Score: " + score + "/100");
                System.out.println("Grade: " + grade);
                System.out.println("Remark: " + remark);
                
                count++; // Increment student count only after a valid score is processed
            }
        }

        // Final summary showing how many students scored each grade
        System.out.println("\n===== SUMMARY OF GRADES =====");
        System.out.println("Grade 1: " + g1);
        System.out.println("Grade 2: " + g2);
        System.out.println("Grade 3: " + g3);
        System.out.println("Grade 4: " + g4);
        System.out.println("Grade 5: " + g5);
        System.out.println("Grade 6: " + g6);
        System.out.println("Grade 7: " + g7);
        System.out.println("Grade 8: " + g8);
        System.out.println("Grade 9: " + g9);
        System.out.println("=============================");

        scanner.close();
    }
}