package com.example;
import javax.swing.JOptionPane;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        double temp;
        double newtemp;
        String unit;
        System.out.println("Enter the temperature");
        temp = reader.nextDouble();
        System.out.println("Enter the unit (C or F)");
        unit = reader.next().toUpperCase().trim();

        newtemp = (unit.equals("C")) ? (temp -32 ) * 5 / 9 : (temp * 9 / 5) + 32;
        System.out.printf("%.1f° %s", newtemp, unit);
    }
     }
