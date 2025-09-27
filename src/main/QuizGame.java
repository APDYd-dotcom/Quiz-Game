package main;

import java.util.Scanner;

	public class QuizGame {

	    public static void main(String[] args) {

	        // --- 1. SETUP ---
	        // Scanner object to read user input
	        Scanner inputScanner = new Scanner(System.in);
	        // Variable to keep track of the user's score
	        int score = 0;

	        // --- 2. DATA: QUESTIONS, OPTIONS, AND ANSWERS ---
	        // Storing questions, options, and answers in arrays for easy management.
	        String[] questions = {
	            "1. Which keyword is used to define a constant in Java?",
	            "2. Which of these is a reference data type?",
	            "3. What is the entry point of a Java program?",
	            "4. Which data structure uses a LIFO (Last-In, First-Out) principle?",
	            "5. What will be the output of `System.out.println(5 / 2);` in Java?"
	        };

	        // 2D array for options. The first index corresponds to the question number.
	        String[][] options = {
	            {"A. static", "B. final", "C. const", "D. define"},
	            {"A. int", "B. double", "C. boolean", "D. String"},
	            {"A. The start() method", "B. The main() method", "C. The init() method", "D. The run() method"},
	            {"A. Queue", "B. Array", "C. Stack", "D. LinkedList"},
	            {"A. 2.5", "B. 2", "C. 3", "D. 2.0"}
	        };

	        // Array for correct answers. The index corresponds to the question number.
	        char[] correctAnswers = {'B', 'D', 'B', 'C', 'B'};

	        // --- 3. PROGRAM FLOW AND LOGIC ---
	        // Loop through each question.
	        for (int i = 0; i < questions.length; i++) {
	            System.out.println(questions[i]); // Display the current question

	            // Display the options for the current question
	            for (int j = 0; j < options[i].length; j++) {
	                System.out.println(options[i][j]);
	            }

	            char userAnswer;
	            // --- INPUT VALIDATION ---
	            // Use a do-while loop to ensure the user enters a valid option (A, B, C, or D).
	            while (true) {
	                System.out.print("Enter your answer (A, B, C, or D): ");
	                // Read the user's input, convert to uppercase, and trim whitespace.
	                String line = inputScanner.nextLine().toUpperCase().trim();

	                if (line.length() == 1 && "ABCD".contains(line)) {
	                    userAnswer = line.charAt(0);
	                    break; // Exit the loop if input is valid
	                } else {
	                    System.out.println("Invalid input. Please enter only A, B, C, or D.");
	                }
	            }

	            // --- LOGIC AND COMPUTATION ---
	            // Check the answer using a mix of if and switch statements as required.

	            // Using 'if' statement for the first three questions.
	            if (i < 3) {
	                if (userAnswer == correctAnswers[i]) {
	                    System.out.println("Correct!\n");
	                    score++; // Increment score for a correct answer
	                } else {
	                    System.out.println("Incorrect. The correct answer was: " + correctAnswers[i] + "\n");
	                }
	            }
	            // Using 'switch' statement for the remaining questions.
	            else {
	                switch (userAnswer) {
	                    case 'A':
	                    case 'B':
	                    case 'C':
	                    case 'D':
	                        if (userAnswer == correctAnswers[i]) {
	                            System.out.println("Correct!\n");
	                            score++; // Increment score for a correct answer
	                        } else {
	                            System.out.println("Incorrect. The correct answer was: " + correctAnswers[i] + "\n");
	                        }
	                        break;
	                    // No default case needed here because the while loop already validated the input.
	                }
	            }
	        }

	        // --- 4. FINAL SCORE CALCULATION AND OUTPUT ---
	        // Calculate the final score as a percentage.
	        // Cast 'score' to double for floating-point division.
	        double finalScorePercentage = ((double) score / questions.length) * 100;

	        System.out.println("=============================");
	        System.out.println("       Quiz Complete!        ");
	        System.out.println("=============================");
	        System.out.println("Your final score:");
	        System.out.println("You answered " + score + " out of " + questions.length + " questions correctly.");
	        System.out.printf("Your score is: %.2f%%\n", finalScorePercentage);

	        // Close the scanner to prevent resource leaks
	        inputScanner.close();
	    }
	}
