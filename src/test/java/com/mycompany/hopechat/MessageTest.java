/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hopechat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author hopem
 */
public class MessageTest {

    /**
     * This test class was obtained using the help of: Emeris School of Computer
     * Science.(9 April 2025).[PROG121 Unit Testing getting started].Avaliable
     * at:https://youtu.be/MOhiM2SXZl0?si=seE549Bw4FTyexx0 (Accessed: 18 May
     * 2026)
     */
    public MessageTest() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    /**
     * Test of checkRecipientnum method, of class Message.
     */
    @Test
    public void testCheckRecipientnum() {
        Message instance = new Message();
        assertTrue(instance.checkRecipientnum("+27718693002"));
        assertFalse(instance.checkRecipientnum("08575975889"));
    }

    /**
     * Test of checkMessagelength method, of class Message.
     */
    @Test
    public void testCheckMessagelength() {
        Message instance = new Message();
        assertTrue(instance.checkMessagelength("Hi Mike, can you join us for dinner tonight?"));
        assertFalse(instance.checkMessagelength("H".repeat(251)));//This will repeat the letter h 251 which is more the charaters expected.
    }

    /**
     * Test of generatemessageID method, of class Message.
     */
    @Test
    public void testGeneratemessageID() {
        Message instance = new Message();
        String result = instance.generatemessageID();
        assertEquals(10, result.length());
        /*
        Code Attribution
        Validation using the matches() method and regex patterns
        learned from Oracle Java Documentation: https://docs.oracle.com/javase/tutorial/essential/regex/
        Date: Accessed 18 May 2026
         */
        assertTrue(result.matches("[0-9]{10}"));
    }

    /**
     * Test of createMessageHash method, of class Message.
     */
    @Test
    public void testCreateMessageHash() {
        String messageID = "0069234156";
        int messageNum = 0;
        String msg = "Hi Mike, can you join us for dinner tonight?";
        Message instance = new Message();
        String expResult = "00:0:HITONIGHT";
        String result = instance.createMessageHash(messageID, messageNum, msg);
        assertEquals(expResult, result);

    }

    /**
     * Test of storeMsgJSON method, of class Message.
     */
    @Test
    public void testStoreMsgJSON() {
        System.out.println("storeMsgJSON");
        String messageID = "0069234156";
        String messageHash = "00:0:HIPAYMENT";
        String recipient = "+27718693002";
        String message = "Hi Keegan, did you receive the payment?";
        Message instance = new Message();
        instance.storeMsgJSON(messageID, messageHash, recipient, message);

    }

    /**
     * Test of longestStoredMessage method, of class Message.
     */
    @Test
    public void testLongestStoredMessage() {
        Message instance = new Message();
        instance.storedMessage.add("Can you come over?");
        instance.storedMessage.add("Hey Ash");
        instance.storedMessage.add("Where were you? I had asked you to come on time, you disapointed me yet again!");
        String expResult = "Where were you? I had asked you to come on time, you disapointed me yet again!";
        String result = instance.longestStoredMessage();
        assertEquals(expResult, result);
    }

}
