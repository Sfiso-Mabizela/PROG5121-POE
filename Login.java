/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationservice;

/**
 *
 * @author Sfiso
 */
public class Login { 
 private String user;
 private String pass;
 private String cell;
 private String firstName;
 private String lastName;
 
   
   public boolean checkUserName(String user){
      return user.contains("_") && user.length() <=5;
  }
   
  
   public boolean checkPasswordComplexity(String pass) {
       boolean hasCap = !
       pass.equals(pass.toLowerCase());
    boolean hasNum = pass.matches(".*\\d.*");
    boolean hasSpecial = pass.matches(".*[!@#$%^&*()].*");
    if(pass.length() >=8 && hasCap && hasNum && hasSpecial){
        return true;
    } else{
        return false;}
   }
    
public String registerUser(String user, String pass) {
  if(!checkUserName(user)){
           return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters.";
        }else if(!checkPasswordComplexity(pass)){
               return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.";
                }else{
                     return "The user has been registered successfully";
                 }
                }
                    

public boolean
        checkCellPhoneNumber(String cell){
           String cellRegex = "^\\+27\\d{9}$";

             return cell.matches(cellRegex);
        }

public boolean loginUser(String enteredUser, String storedUser, String enteredPass, String storedPass){
    return enteredUser.equals(storedUser) && enteredPass.equals(storedPass);
}

    public String returnLoginStatus(boolean isLoggedIn, String firstName, String lastName){
        if(isLoggedIn){
            return "Welcome "  + firstName + ", " + lastName + " it is great to see you again.";
        }else{ return "Username or password incorrect, please try again";
          }
           }
   
}
