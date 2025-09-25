/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package singly;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Singly {

    /**
     * @param args the command line arguments
     */
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Methods list = new Methods();

        int choice = -1;
        while (choice != 5) {
            System.out.println("\n--- Singly Linked List Menu ---");
            System.out.println("1. Insert at Head");
            System.out.println("2. Insert at Tail");
            System.out.println("3. Delete by Value");
            System.out.println("4. Traverse Forward");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = safeNextInt(sc);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter value to insert at head: ");
                    int value = safeNextInt(sc);
                    list.insertAtHead(value);
                }
                case 2 -> {
                    System.out.print("Enter value to insert at tail: ");
                    int value = safeNextInt(sc);
                    list.insertAtTail(value);
                }
                case 3 -> {
                    System.out.print("Enter value to delete: ");
                    int value = safeNextInt(sc);
                    if (list.deleteByValue(value)) {
                        System.out.println("Deleted successfully!");
                    } else {
                        System.out.println("Value not found.");
                    }
                }
                case 4 -> {
                    System.out.println("Current list (head -> tail):");
                    list.traverseForward();
                }
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }


    private static int safeNextInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Please enter an integer: ");
                sc.next(); 
        }
    }
}
}