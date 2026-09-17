/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.static_v_non.static_examples;

/**
 *
 * @author Contributor
 */
public class Static_V_NonStatic_Examples {

    public static void main(String[] args) {
        exampleClass person1 = new exampleClass("Alice");  // totalPeople=1, person1.name="Alice"
        exampleClass person2 = new exampleClass("Bob");    // totalPeople=2, person2.name="Bob"
        exampleClass person3 = new exampleClass("Charlie");  // totalPeople=3, person3.name="Charlie"

        System.out.println("Total People: " + exampleClass.getTotalPeople());
        System.out.println("Name of Person 1: " + person1.getName());
        System.out.println("Name of Person 2: " + person2.getName());
        System.out.println("Name of Person 3: " + person3.getName());
    }
}
