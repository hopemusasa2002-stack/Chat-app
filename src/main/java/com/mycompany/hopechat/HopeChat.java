package com.mycompany.hopechat;

import java.util.Scanner;
/**
 *
 * @author ST10526976
 */
public class HopeChat {

    public static void main(String[] args) {   
    Scanner sc = new Scanner(System.in);
    ChatSystem cs = new ChatSystem ();
    Message msg = new Message ();
   
      //This method is the switch method it creates a menu the user can select from.
      
       int choice;
       
        while (true){ /**
         * The purpose of this while loop is for when the user has completed filling
         *in their info they can go back to the menu.
         */   System.out.println("**********Welcome to HopeChat**********");
             String menu = """
                            =======Main Menu========
                     Select Option
                      1. Register
                      2. Login 
                      3. Exit
                         """;
        System.out.println(menu);
                
        choice = sc.nextInt(); sc.nextLine();
          
     //this method is for the registration, Once the user inserts number 1 this is what is will show.  
    switch (choice) {
    case 1:
        System.out.println("Create your account\n");
        System.out.println("Enter in your First Name:");
        String Fname = sc.nextLine();
        cs.setFname(Fname);
                    
        System.out.println("\nEnter in your Last Name: ");
        String Lname = sc.nextLine();
        cs.setLname(Lname);
                    
        System.out.print("\nEnter your username: ");
        String un = sc.nextLine();
        while (cs.checkUsername(un) == false) {
            
        System.out.println("Username is not correctly formatted;\n" +
        "please ensure that your username contains an underscore and is no\n" +
        "more than five characters in length.\nTry again:");
          un = sc.nextLine();
        }
        
        cs.setUsername(un);

        System.out.print("\nCreate your password: ");
        String  pw = sc.nextLine();
        while (cs.checkPassword(pw) == false) {
                        
        System.out.println("Password is not\n" +
        "correctly formatted;\n" +
        "please ensure that the password\n" +
        "contains at least eight characters, a capital letter, a number, and a special character.\nTry again:");
        pw = sc.nextLine();
        }
        
        cs.setPassword(pw);
        System.out.print("\nEnter your phone number: ");
        String pn = sc.nextLine();
        while (cs.checknum(pn) == false) {
                        
        System.out.println("Cell phone number incorrectly formatted or does not contain international code.\nTry again:");
        pn = sc.nextLine();
         }
        
        cs.setphoneNumber(pn);
        System.out.println("\n Account created successfully!\n");
        break;
                    
    case 2://this method insures that the user implemeted the right username and password in order to login.
        System.out.print("Enter username: ");
        String loginUser = sc.nextLine();
        while (!loginUser.equals(cs.getUsername())) {
        loginUser = sc.nextLine();
                }
        
        System.out.print("Enter password: ");
        String loginPass = sc.nextLine();
        while (!loginPass.equals(cs.getPassword())) {
        System.out.println("Wrong password entered. Try again:");
        loginPass = sc.nextLine();
                }

        System.out.println("\nWelcome Back, " + cs.getFname() + " " + cs.getLname() + "\nIt's great having you back\n"); 
        //Once the registration is complete this message will pop up, which implies they have successfully logined in.
                 
        msg.messageMenu();// This line of code invokes the method from the message class, which display the message menu and allows the user to start messaging once they have sucessfully logged in.
                 break;
                 
    case 3:
        System.out.println("Exiting HopeChat \n Goodbye!");
        break;
        default:
        System.out.println("Invalid choice. Please select option 1 to 3:");
           }
        }
    }
}

                           
      

        
    

    
    
    
    
   

