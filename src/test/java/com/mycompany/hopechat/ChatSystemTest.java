package com.mycompany.hopechat;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author hopem
 */
public class ChatSystemTest {
    
    /**
    *This test class was obtained using the help of:
    * Emeris School of Computer Science.(9 April 2025).[PROG121 Unit Testing getting started].Avaliable at:https://youtu.be/MOhiM2SXZl0?si=seE549Bw4FTyexx0 (Accessed: 12 April 2026)
    */
    
    public ChatSystemTest() {
    }

    /**
     * Test of getUsername method, of class ChatSystem.
     */
    @Test
    public void testGetUsername() {
        ChatSystem instance = new ChatSystem();
        String expResult = "Kyl_";
        instance.setUsername("Kyl_");
        String result = instance.getUsername();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setUsername method, of class ChatSystem.
     */
    @Test
    public void testSetUsername() {
        System.out.println("setUsername");
        String username = "Kyl_";
        ChatSystem instance = new ChatSystem();
        instance.setUsername(username);
       
    }

    /**
     * Test of getPassword method, of class ChatSystem.
     */
    @Test
    public void testGetPassword() {
        ChatSystem instance = new ChatSystem();
        String expResult = "Ch&&sec@ke99!";
        instance.setPassword("Ch&&sec@ke99!");
        String result = instance.getPassword();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setPassword method, of class ChatSystem.
     */
    @Test
    public void testSetPassword() {
        System.out.println("setPassword");
        String password = "";
        ChatSystem instance = new ChatSystem();
        instance.setPassword(password);
        
    }

    /**
     * Test of getphoneNumber method, of class ChatSystem.
     */
    @Test
    public void testGetphoneNumber() {
        System.out.println("getphoneNumber");
        ChatSystem instance = new ChatSystem();
        String expResult = "+27834568734";
        instance.setphoneNumber("+27834568734");
        String result = instance.getphoneNumber();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setphoneNumber method, of class ChatSystem.
     */
    @Test
    public void testSetphoneNumber() {
        System.out.println("setphoneNumber");
        String phoneNumber = "";
        ChatSystem instance = new ChatSystem();
        instance.setphoneNumber(phoneNumber);
        
    }

    /**
     * Test of checkUsername method, of class ChatSystem.
     */
    @Test
    public void testCheckUsername() {  
        ChatSystem instance = new ChatSystem();
        assertTrue(instance.checkUsername("Kyl_1"));
        assertFalse(instance.checkUsername("kyle!!!!!!!!!!"));
     
    }

    /**
     * Test of checkPassword method, of class ChatSystem.
     */
    @Test
    public void testCheckPassword() {
        ChatSystem instance = new ChatSystem();
       assertTrue(instance.checkPassword("Ch&&sec@ke99!"));
       assertFalse (instance.checkPassword("password")); 
    }

    /**
     * Test of checkNum method, of class ChatSystem.
     */
    @Test
    public void testChecknum() {
        ChatSystem instance = new ChatSystem();
        assertTrue (instance.checknum("+27834568734"));
        assertFalse(instance.checknum("0834568734"));   
    }

    /**
     * Test of registerUser method, of class ChatSystem.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        String phoneNumber = "+27834568734";
        ChatSystem instance = new ChatSystem();
        String result = instance.registerUser(username, username, username, password, phoneNumber);
        
                
    }

    /**
     * Test of getFname method, of class ChatSystem.
     */
    @Test
    public void testGetFname() {
        System.out.println("getFname");
        ChatSystem instance = new ChatSystem();
        String expResult = "Hope";
        instance.setFname("Hope");
        String result = instance.getFname();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setFname method, of class ChatSystem.
     */
    @Test
    public void testSetFname() {
        System.out.println("setFname");
        String Fname = "Hope";
        ChatSystem instance = new ChatSystem();
        instance.setFname(Fname);
        
    }

    /**
     * Test of getLname method, of class ChatSystem.
     */
    @Test
    public void testGetLname() {
        System.out.println("getLname");
        ChatSystem instance = new ChatSystem();
        String expResult = "Musasa";
        instance.setLname("Musasa");
        String result = instance.getLname();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setLname method, of class ChatSystem.
     */
    @Test
    public void testSetLname() {
        System.out.println("setLname");
        String lname = "Musasa";
        ChatSystem instance = new ChatSystem();
        instance.setLname(lname);
    }

    /**
     * Test of login method, of class ChatSystem.
     */
    @Test
    public void testLogin() {
        System.out.println("login");
        ChatSystem instance = new ChatSystem();
        instance.setUsername("kyl_1");
        instance.setPassword("Ch&&sec@ke99!");
        assertTrue (instance.login("kyl_1","Ch&&sec@ke99!"));
        assertFalse  (instance.login("Wrong Username", "Wrong password"));
    }
    
}
