/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationservice;

/**
 *
 * @author Sfiso
 */
 import java.util.Scanner;

   public class RegistrationService { public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

                   System.out.println("\n==== Welcome to NewGenCom ====\n");

    System.out.print("Enter User: ");
    String user = input.nextLine();

    System.out.print("Enter Password: ");
    String pass = input.nextLine();

    System.out.print("Enter [SA] Cell Number: ");
    String cell = input.nextLine();

    // UserName conditions
    if(!(user.contains("_") && user.length() <=5)){
        System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
    }else {
        System.out.println("User name successfully captured");
    }

    // Password conditions
    boolean hasCap = !
            pass.equals(pass.toLowerCase());
    boolean hasNum = pass.matches(".*\\d.*");
    boolean hasSpecial = pass.matches(".*[!@#$%^&*()].*");
    if(pass.length() >= 8 && hasCap && hasNum && hasSpecial){
        System.out.println("Password successfully captured");
    }else{
        System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        return;
    }



    // Cell Number conditions

      //--- REFERENCE FOR TASK 1 (b) ---
      //This regular expression was researched to validate
      //SA international phone format (+27)
      //Source: Oracle Java Documentation - Pattern Class
      //Link: https://docs.oracle.com/javase/8/docs/api/java/util/regex/pattern.html
      String cellRegex = "^\\+27\\d{9}$";

    if(cell.matches(cellRegex)){
        System.out.println("Cell phone number successfully added");
    }else {
        System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
    }

System.out.println("\n====LOGIN====\n");
    System.out.print("Enter First Name: ");
    String firstName = input.nextLine();


    System.out.print("Enter Last Name: ");
    String lastName = input.nextLine();


    System.out.print("Enter Username: ");
    String loginUser = input.nextLine();

    System.out.print("Enter Password: ");
    String loginPass = input.nextLine();

if(loginUser.equals(user) && loginPass.equals(pass)){
    System.out.print("Welcome " + firstName + ", " + lastName + " it is great to see you again.");
}else{
    System.out.print("Username or password incorrect, please try again.");

}
   
    }
}
