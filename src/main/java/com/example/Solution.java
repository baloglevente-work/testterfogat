/*
* File: Solution.java
* Author: Balog Levente
* Copyright: 2026, Balog Levente
* Date: 2026-02-09
* Github: https://github.com/
* Licenc: MIT
*/
 



package com.example;

import java.util.Scanner;


public class Solution {
    public void startTask01() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Testátló: ");
        String diagonalStr = sc.nextLine();
        double diagonal = Double.parseDouble(diagonalStr);
        double volume = calcvolume(diagonal);
        System.out.println("Térfogat: " + volume);
        System.out.printf("Térfogat: %10.2f\n", volume);
        sc.close();

    }

    public double calcvolume(double diagonal) {
        return  Math.pow(diagonal, 3)/Math.sqrt(27);
    }
    
}
