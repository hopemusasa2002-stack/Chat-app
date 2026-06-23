package com.mycompany.hopechat;

import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author hopem
 */
public class Message {

    Scanner sc = new Scanner(System.in);

    /*
    *The logic of the below code was created using the assistance of Coding with John
    *Alex Lee.(2021).LinkedList vs ArrayList in Java Tutorial - Which Should You Use?
    *URL:https://youtu.be/5dscMs2hnDI?si=QtY2I7JjFyvcrvUE
    *Date: Accessed on 22 June 2026
     */
    ArrayList<String> sentMessage = new ArrayList<>();//Stores messages that have been successfully sent by the user
    ArrayList<String> storedMessage = new ArrayList<>();//Stores messages that have been stored for then to be viewed
    ArrayList<String> disgardMessage = new ArrayList<>();//Stores message that the user chose to disgard

    ArrayList<String> sentMessageHash = new ArrayList<>();//Stores the generated hash for each sent message
    ArrayList<String> sentMessageIDs = new ArrayList<>();//Stores the message IDs generated for each sent message
    ArrayList<String> sentRecipients = new ArrayList<>();//Stores the recipient number for each sent message

    ArrayList<String> storedmessageHash = new ArrayList<>();//Stores the generated hash for each message
    ArrayList<String> storedmessageIDs = new ArrayList<>();//Stores the message IDs generated for eavh message
    ArrayList<String> storedrecipients = new ArrayList<>();//Stores the recipient number for each message

    public boolean checkRecipientnum(String Recipientnum) {
        String regex = "\\+27\\d{2}\\d{3}\\d{4}";
        return Recipientnum != null && Recipientnum.matches(regex);
        //The line of code assisted by tutor: st10441309 (I took this line of code from my chat system class.)
    }

    public boolean checkMessagelength(String msg) { //This line code ensures that the message charater is no more than 250 charaters.
        return msg.length() <= 250;
    }

    /*
    *Code was created using the assistance of GeeksForGeeks
    *URL:https://www.geeksforgeeks.org/java/java-util-random-class-java/
    *Date: Accessed on 15 May 2026
     */
    public String generatemessageID() {//This line of code will generate the message ID
        Random rnd = new Random();//this method will be used to generate random numbers 
        String messageID = "";

        for (int i = 0; i < 10; i++) { //This line of code ensures that the number generated is no more than 10 
            messageID += rnd.nextInt(10);
        }
        return messageID;
    }

    public String createMessageHash(String messageID, int messageNum, String msg) {//The following line of code creates the message hash 
        String[] words = msg.split(" ");
        String firstWord = words[0];
        /*
        The replaceAll method was created using the assistance of: Complete Era
        URL:https://completeera.com/remove-punctuation-string-java-easy-steps-2/
        Date: Accessed on 18 May 2026
         */
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");//the replaceAll method was used to remove punctions from the hash 
        String hash = messageID.substring(0, 2) + ":" + messageNum + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();

        return hash;
    }

    /*
    *The logic of the code was created using the assistance of GeeksForGeeks
    *URL:https://www.geeksforgeeks.org/java/filewriter-class-in-java/
    *Date: Accessed on 16 May 2026
    
    /*The JSON file logic was adapted with the assistanc of BroCodez
    BroCodez.(2020).How to WRITE FILES with Java in 8 mintues!
    URL:https://www.youtube.com/watch?v=Pg0aoSbrqOE&t=9s
    Date: Accessed 16 May 2026
     */
    public void storeMsgJSON(String messageID, String messageHash, String recipient, String message) {
        //this method stores the message in a JSON file 
        try (FileWriter wtr = new FileWriter("msg.json", true)) {//this attempts to write the message into the JSON file 

            wtr.write("{\n");//wtr.write writes the information into the JSON file
            wtr.write("\"MessageID\": \"" + messageID + "\",\n");
            wtr.write("\"MessageHash\": \"" + messageHash + "\",\n");
            wtr.write("\"Recipient\": \"" + recipient + "\",\n");
            wtr.write("\"Message\": \"" + message + "\",\n");
            wtr.write("}\n");
            wtr.close();//this closes the file after writing
        } catch (IOException e) {//this will display an error if the message file can noy be stored (This happens if the try fails)
            System.out.println("ERROR! Message has not been stored!!");
        }
    }

    //This method will be used to dsiplay the longest message stored
    public String longestStoredMessage() {
        String longest = "";
        for (String msg : storedMessage) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return longest;
    }

    public void messageMenu() {//The method below is the is created to display the message menu

        int choice;

        while (true) {
            System.out.println("===========================");
            System.out.println("\tMessage menu");
            System.out.println("===========================");

            String menu = """
                      1. Send Message
                      2. Recently sent messages!
                      3. Quit
                      4. Stored message
                      """;
            System.out.println(menu);
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter the number of messages you would like to send: ");//This asks the user for how many messages they would like to add

                    int numMessages = sc.nextInt();
                    sc.nextLine();

                    for (int i = 1; i <= numMessages; i++) { // this line of code allow the user to input the number of messages they would like to add
                        System.out.println("Message " + i);
                        System.out.println("\nPlease enter the recipient number: ");
                        String rNum = sc.nextLine();

                        while (!checkRecipientnum(rNum)) {
                            System.out.println("The cellphone number is incorrectly formated!");
                            System.out.print("\nPlease re-enter the cellphone number again:");
                            rNum = sc.nextLine();
                        }

                        System.out.println("\nEnter your message:");//this line asks for the user to input their message
                        String msg = sc.nextLine();

                        while (!checkMessagelength(msg)) {
                            System.out.println("The message should not be more than 250 charater long. \n Please re-enter the message again:");
                            msg = sc.nextLine(); //this method ensures that if the message is more than 250 charaters long it does not go through
                        }
                        String messageID = generatemessageID();//the following method allows the generated message ID and message Hash to display everything a message is entered 
                        String MessageHash = createMessageHash(messageID, i, msg);

                        //this ask the user what they would like to do with their message
                        //This is the message menu
                        System.out.println("\n1.Send Message");
                        System.out.println("2.Disregard Message");
                        System.out.println("3.Store Message");
                        int sndChoice = sc.nextInt();
                        sc.nextLine();

                        if (sndChoice == 1) {
                            sentMessage.add(msg);
                            sentRecipients.add(rNum);
                            sentMessageHash.add(MessageHash);
                            sentMessageIDs.add(messageID);

                            //this displays the message hash once the message has been sent         
                            System.out.println("The message has been successfully sent!!");
                            System.out.println("\nRecipient: " + rNum);
                            System.out.println("Message\n" + msg);
                            System.out.println("Message ID " + messageID);
                            System.out.println("Message Hash " + MessageHash);
                        } else if (sndChoice == 2) {
                            System.out.println("Press 0 to delete the message.");
                            disgardMessage.add(msg);
                            /*
    *Code was created using the assistance of GeeksForGeeks
    *URL:https://www.geeksforgeeks.org/java/java-user-input-scanner-class/
    *Date: Accessed on 16 May 2026
                             */
                            //this method deletes the message
                            int delete = sc.nextInt();
                            sc.nextLine();
                            if (delete == 0) {
                                System.out.println("Message deleted");
                            }
                        } else if (sndChoice == 3) {//This method displays that the message has been stored into the json file
                            storeMsgJSON(messageID, MessageHash, rNum, msg);
                            System.out.println("Message successfully stored.");
                            storedMessage.add(msg);
                            storedrecipients.add(rNum);
                            storedmessageHash.add(MessageHash);
                            storedmessageIDs.add(messageID);
                        }
                    }

                    break;

                case 2://This method will display the recently sent messages
                    System.out.println("=========== Recently Sent Messages ===========");

                    for (int i = 0; i < sentMessage.size(); i++) {
                        System.out.println("Recipient: " + sentRecipients.get(i));
                        System.out.println("Message: " + sentMessage.get(i));
                        System.out.println("MessageID: " + sentMessageIDs.get(i));
                        System.out.println("Hash: " + sentMessageHash.get(i));

                    }
                    break;

                case 3:
                    System.out.println("Thank you for chating with HopeChat!!");
                    return;

                case 4://The following will be the menu for the stored messages 
                    System.out.println("--------Stored Messages---------");
                    System.out.println("1. Display Stored messages");
                    System.out.println("2. Display longest stored messages");
                    System.out.println("3. Search message ID");
                    System.out.println("4. Search Recipient");
                    System.out.println("5. Delete message by Hash");
                    System.out.println("6. Display Report");
                    int storedChoice = sc.nextInt();
                    sc.nextLine();
                    switch (storedChoice) {//The following methods will display the options that are in the menu
                        case 1:
                            System.out.println("Stored Messages");
                            for (String msg : storedMessage) {
                                System.out.println(msg);
                            }
                            break;

                        case 2:
                            System.out.println("The Longest stored message:");
                            System.out.println(longestStoredMessage());
                            break;

                        case 3:
                            System.out.println("Enter your message ID: ");
                            String searchID = sc.nextLine();
                            boolean found = false;
                            for (int i = 0; i < storedmessageIDs.size(); i++) {
                                if (storedmessageIDs.get(i).equalsIgnoreCase(searchID)) {
                                    System.out.println("Message has been Found:");
                                    System.out.println(storedMessage.get(i));
                                    found = true;
                                }

                            }
                            if (!found) {
                                System.out.println("No Message found with that ID");
                            }
                            break;

                        case 4:
                            System.out.println("Enter Recipient:");
                            String recipientSearch = sc.nextLine();

                            for (int i = 0; i < storedrecipients.size(); i++) {
                                if (storedrecipients.get(i).equals(recipientSearch)) {
                                    System.out.println(storedMessage.get(i));

                                }

                            }
                            break;

                        case 5:
                            System.out.println("Enter Message Hash:");
                            String hashSearch = sc.nextLine();
                            for (int i = 0; i < storedmessageHash.size(); i++) {
                                if (storedmessageHash.get(i).equals(hashSearch)) {

                                    storedMessage.remove(i);
                                    storedmessageHash.remove(i);
                                    storedmessageIDs.remove(i);
                                    storedrecipients.remove(i);

                                    System.out.println("Message Deleted successfully.");
                                }

                            }
                            break;

                        case 6:
                            System.out.println("********** MESSAGE REPORT **********");

                            for (int i = 0; i < storedMessage.size(); i++) {
                                System.out.println("Hash: " + storedmessageHash.get(i));
                                System.out.println("Message ID: " + storedmessageIDs.get(i));
                                System.out.println("Recipent: " + storedrecipients.get(i));
                                System.out.println("Message: " + storedMessage.get(i));
                            }
                            System.out.println("********** REPORT COMPLETE **********");
                    }
                    break;
                default:
                    System.out.println("Invalid chose! Please select option 1 to 3:");
                    break;
            }
        }
    }
}
