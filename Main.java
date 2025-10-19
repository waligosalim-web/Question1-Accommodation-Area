/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn1.question1.accommodation.area;

/**
 *
 * @author Yoga
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GymArea gym = new GymArea();
        SwimmingArea swimmingPool = new SwimmingArea();
        AccommodationArea activeArea = gym; // Default to Gym

        Scanner scanner = new Scanner(System.in);
        char command;

        do {
            System.out.println("\n--- Speke Apartments Estates Manager ---");
            System.out.println("Active Area: " + activeArea.getName());
            System.out.println("S Select active area (G = Gym, P = Swimming)");
            System.out.println("W Add occupants");
            System.out.println("X Remove occupants");
            System.out.println("Y Switch ON a light");
            System.out.println("Z Switch OFF a light");
            System.out.println("R Report status");
            System.out.println("Q Quit");
            System.out.print("Enter command: ");

            command = scanner.next().toUpperCase().charAt(0);

            switch (command) {
                case 'S':
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    char areaChoice = scanner.next().toUpperCase().charAt(0);
                    if (areaChoice == 'G') {
                        activeArea = gym;
                    } else if (areaChoice == 'P') {
                        activeArea = swimmingPool;
                    } else {
                        System.out.println("Invalid area choice.");
                    }
                    break;
                case 'W':
                    System.out.print("Enter number of occupants to add: ");
                    if (scanner.hasNextInt()) {
                        int n = scanner.nextInt();
                        if (n > 0) {
                            activeArea.addOccupants(n);
                        } else {
                            System.out.println("Please enter a positive number.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter an integer.");
                        scanner.next(); // consume invalid input
                    }
                    break;
                case 'X':
                    System.out.print("Enter number of occupants to remove: ");
                    if (scanner.hasNextInt()) {
                        int n = scanner.nextInt();
                        if (n > 0) {
                            activeArea.removeOccupants(n);
                        } else {
                            System.out.println("Please enter a positive number.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter an integer.");
                        scanner.next(); // consume invalid input
                    }
                    break;
                case 'Y':
                    System.out.print("Enter light number (1-3) to switch ON: ");
                    if (scanner.hasNextInt()) {
                        int lightNum = scanner.nextInt();
                        activeArea.switchOnLight(lightNum);
                    } else {
                        System.out.println("Invalid input. Please enter an integer.");
                        scanner.next(); // consume invalid input
                    }
                    break;
                case 'Z':
                    System.out.print("Enter light number (1-3) to switch OFF: ");
                    if (scanner.hasNextInt()) {
                        int lightNum = scanner.nextInt();
                        activeArea.switchOffLight(lightNum);
                    } else {
                        System.out.println("Invalid input. Please enter an integer.");
                        scanner.next(); // consume invalid input
                    }
                    break;
                case 'R':
                    System.out.println(activeArea.getStatus());
                    break;
                case 'Q':
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid command.");
            }
        } while (command != 'Q');

        scanner.close();
    }
}
