/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany;

import com.mycompany.registrationservice.Login;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Sfiso
 */
public class LoginTest {
    
    public LoginTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkUserName method, of class Login.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String user = "kyle!!!!!!!";
        Login instance = new Login();
        boolean result = instance.checkUserName(user);
        assertFalse(result);
        // TODO review the generated test code and remove the default call to fail.
    
        user = "kyl_1";
        result = instance.checkUserName(user);
        assertTrue(result);
         // results True
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        
        Login instance = new Login();
       
        //Test Fail
        String pass = "password";
        assertFalse(instance.checkPasswordComplexity(pass));
        
       // Test Pass
       pass = "Ch&&sec@ke99!";
        assertTrue(instance.checkPasswordComplexity(pass));
        
      }

    

    /**
     * Test of checkCellPhoneNumber method, of class Login.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
         Login instance = new Login();
        // Test Fail
        String cell = "08966553";
        assertFalse(instance.checkCellPhoneNumber(cell));
       
        // Test Pass
        cell= "+27838968976";
        assertTrue(instance.checkCellPhoneNumber(cell));
     }
    
    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String enteredUser = "kyl_1";
        String storedUser = "kyl_1";
        String enteredPass = "Ch&&sec@ke99";
        String storedPass = "Ch&&sec@ke99";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.loginUser(enteredUser, storedUser, enteredPass, storedPass);
        assertEquals(expResult, result);
      
       // fail Login
        enteredPass = "password";
        expResult = false;
        result = instance.loginUser(enteredUser, storedUser, enteredPass, storedPass);
        assertEquals(expResult, result);
        }

    /**
     * Test of returnLoginStatus method, of class Login.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        boolean isLoggedIn = true;
        String firstName = "Kyle";
        String lastName = "Place";
        Login instance = new Login();
        String expResult = "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        String result = instance.returnLoginStatus(isLoggedIn, firstName, lastName);
        assertEquals(expResult, result);
        
        // Fail
         isLoggedIn = false;
        expResult = "Username or password incorrect, please try again";
        result = instance.returnLoginStatus(isLoggedIn, firstName, lastName);
           assertEquals(expResult, result);
    }
    
    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String user = "kyl_1";
        String pass = "Ch&&sec@ke99!";
        Login instance = new Login();
        String expResult = "The user has been registered successfully";
        String result = instance.registerUser(user, pass);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }
}
