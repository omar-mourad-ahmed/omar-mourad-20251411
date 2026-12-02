/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment7;

import java.util.Scanner;

/**
 *
 * @author msi
 */
public class Assignment7 {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        System.out.print("Enter the length: ");
        double length = input.nextDouble();
        System.out.print("Enter the width: ");
        double width = input.nextDouble();

        Rectangle rect = new Rectangle(length, width);

        System.out.println("\n--- Rectangle Information ---");
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Is square? " + (rect.isSquare() ? "Yes" : "No"));

        input.close();
    }
}
