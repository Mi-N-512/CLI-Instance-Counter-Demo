/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.static_v_non.static_examples;

/**
 *
 * @author Contributor
 */
public class exampleClass {
    private String name;  // instance variable
    private static int totalPeople = 0;  // static variable shared among all instances

    public exampleClass(String name) {
         this.name = name;
        totalPeople++;  // Increment the static variable for each new Person
    }

    

    public String getName() {
        return name;
    }

    public static int getTotalPeople() {
        return totalPeople;
    }
}
