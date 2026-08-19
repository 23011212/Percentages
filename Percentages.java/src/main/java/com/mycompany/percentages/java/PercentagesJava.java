/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages.java;

/**
 *
 * @author 23011212
 */
public class PercentagesJava {

    public static void main(String[] args) {
        double x =2.0;
        double y =5.0;
        double percentage = computePercentage(x,y);
        System.out.println("2.0 is " + percentage + "%" + "of 5.00");
    }
    public static double computePercentage( double a, double b){
        return (a/b)*100;
    }
}
