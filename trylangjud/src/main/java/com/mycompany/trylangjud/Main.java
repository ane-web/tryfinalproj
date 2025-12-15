/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trylangjud;


public class Main {
    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (Standard Java Practice)
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FlashcardFrame().setVisible(true);
            }
        });
    }
}
