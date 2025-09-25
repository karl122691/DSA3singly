/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singly;

/**
 *
 * @author ADMIN
 */
public class Methods {
private static class Node {
        int data;
        Node next;
        Node(int value) { this.data = value; }
    }

    private Node head;

    
    void insertAtHead(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

 
    void insertAtTail(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

 
    boolean deleteByValue(int value) {
        if (head == null) return false;

        if (head.data == value) {
            head = head.next;      
            return true;
        }

        Node temp = head;
        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }
        if (temp.next == null) return false; 

        temp.next = temp.next.next;          
        return true;
    }

 
    void traverseForward() {
        Node temp = head;
        if (temp == null) {
            System.out.println("(empty)");
            return;
        }
        while (temp != null) {
            System.out.print(temp.data + (temp.next != null ? " -> " : ""));
            temp = temp.next;
        }
        System.out.println();
    }
}