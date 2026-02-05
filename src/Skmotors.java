/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.skmotors;

import java.text.DecimalFormat;
import java.util.Scanner;

/**
 *
 * @author mac
 */
public class Skmotors {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // --- 1. Entering Vehicle Details (Requirement 2) ---
        System.out.println("=== SK MOTORS: VEHICLE ENTRY ===");
        
        System.out.print("Enter Registration Number: ");
        String regNumber = input.nextLine(); 
        
        System.out.print("Enter Vehicle Cost (UGX): ");
        double vehicleCost = input.nextDouble();
        
        System.out.print("Enter Total Expenses Incurred (UGX): ");
        double otherExpenses = input.nextDouble();
        
        // Calculating total investment to use for Profit/Loss later
        double totalCostBasis = vehicleCost + otherExpenses;
        
        System.out.println("\nVehicle " + regNumber + " has been registered successfully.");
        System.out.println("----------------------------------");

        // --- 2. Accepting 3 Bidders (Main Requirement) ---
        System.out.println("Please enter the bids for 3 potential buyers:");
        
        System.out.print("Bidder 1 Name: ");
        String n1 = input.next();
        System.out.print("Bid Amount (UGX): ");
        double b1 = input.nextDouble();

        System.out.print("Bidder 2 Name: ");
        String n2 = input.next();
        System.out.print("Bid Amount (UGX): ");
        double b2 = input.nextDouble();

        System.out.print("Bidder 3 Name: ");
        String n3 = input.next();
        System.out.print("Bid Amount (UGX): ");
        double b3 = input.nextDouble();

        // --- 3. Selecting the Highest Bidder ---
        double winningBid;
        String winner;

        if (b1 >= b2 && b1 >= b3) {
            winningBid = b1;
            winner = n1;
        } else if (b2 >= b1 && b2 >= b3) {
            winningBid = b2;
            winner = n2;
        } else {
            winningBid = b3;
            winner = n3;
        }

        System.out.println("\n>>> AUCTION WINNER: " + winner + " with UGX " + String.format("%.0f", winningBid));

        // --- 4. Capturing Deposit and Balance Left (Requirement 1 & 2) ---
        System.out.print("Enter the deposit made by " + winner + " (UGX): ");
        double deposit = input.nextDouble();
        
        // Requirement: Show balance left
        double balanceLeft = winningBid - deposit;

        // --- 5. Computing Profit/Loss (Requirement 3) ---
        double profitOrLoss = winningBid - totalCostBasis;

        // --- 6. Final Display Output ---
        System.out.println("\n==================================");
        System.out.println("       SK MOTORS FINAL RECEIPT    ");
        System.out.println("==================================");
        System.out.println("Vehicle Reg No:  " + regNumber);
        System.out.printf("Vehicle Cost:    UGX %.0f%n", vehicleCost);
        System.out.printf("Total Expenses:  UGX %.0f%n", otherExpenses);
        System.out.println("----------------------------------");
        System.out.println("Winning Bidder:  " + winner);
        System.out.printf("Total Sale Price: UGX %.0f%n", winningBid);
        System.out.printf("Deposit Paid:    UGX %.0f%n", deposit);
        System.out.printf("BALANCE LEFT:    UGX %.0f%n", balanceLeft);
        System.out.println("----------------------------------");
        
        if (profitOrLoss >= 0) {
            System.out.printf("FINAL STATUS: PROFIT OF UGX %.0f%n", profitOrLoss);
        } else {
            System.out.printf("FINAL STATUS: LOSS OF UGX %.0f%n", Math.abs(profitOrLoss));
        }
        System.out.println("==================================");

        input.close();
    }
}