/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.assignment7;

import java.util.Scanner;

/**
 *
 * @author msi
 */
public class assignment7q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of movies: ");
        int n = input.nextInt();
        input.nextLine();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nMovie " + (i + 1) + ":");
            System.out.print("Title: ");
            String title = input.nextLine();
            System.out.print("Director: ");
            String director = input.nextLine();
            System.out.print("Rating (0-10): ");
            double rating = input.nextDouble();
            input.nextLine();

            movies[i] = new Movie(title, director, rating);
        }

        System.out.print("\nWhich movie (1-" + n + ") to update? ");
        int index = input.nextInt() - 1;
        System.out.print("New rating (0-10): ");
        double newRating = input.nextDouble();

        if (index >= 0 && index < n) {
            movies[index].updateRating(newRating);
        } else {
            System.out.println("Invalid movie number.");
        }

        System.out.println("\n--- Movies Information ---");
        for (Movie m : movies) {
            System.out.println("Title: " + m.getMovieTitle()
                    + " | Director: " + m.getDirector()
                    + " | Rating: " + m.getRating()
                    + " | Recommended? " + (m.isRecommended() ? "Yes" : "No"));
        }

        input.close();
    }
    
}
