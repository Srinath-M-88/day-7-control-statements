package javaprograms;

import java.util.*;

//import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

public class operators {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a : ");
//        double a = sc.nextDouble();
//
//        double result = a >= 1000 ? a * 0.10 : 0; // discount
//        double finalAmount = a - result;          // renamed variable
//
//        System.out.println("Final amount = " + finalAmount);
        System.out.println("Enter Marks");
        int marks= sc.nextInt();
        char result = marks>=90? 'o':marks>=80?'a':marks>=70?'b':marks>=60?'b':marks>=50?'c':(marks>35)?'d':'F';
        System.out.println(result);

        sc.close();
    }
}

//eligible to vote or not.
// positive or neg
// even or odd
// leap year pr not
//greater of two number