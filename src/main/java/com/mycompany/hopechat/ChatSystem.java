package com.mycompany.hopechat;

/**
 *
 * @author st10526976 hopem
 */
//Login info
public class ChatSystem {

    protected String Fname;
    protected String Lname;
    protected String Username;
    protected String Password;
    protected String phoneNumber;

    public String getFname() {//they set and get the username , password , phonenumber,name and last name
        /*
      *The pourpose of the getter is that it returns the value of Fname, allows access controll to my data and supports encapsolation. 
         */
        return Fname;
    }

    public void setFname(String Fname) {
        /*
      *The purpose of the setter is is to assign a new value to the varible,it will allow to control how the data is stored and protects my data.
         */
        this.Fname = Fname;
    }

    public String getLname() {
        return Lname;
    }

    public void setLname(String Lname) {
        this.Lname = Lname;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        this.Username = username;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        this.Password = password;
    }

    public String getphoneNumber() {
        return phoneNumber;
    }

    public void setphoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

//Validation Methods
    public boolean checkUsername(String username) {//this method checks the username, it ensures that it contains the correct characters

        boolean checkUsername;

        if (username.contains("_") && username.length() <= 5) {

            return checkUsername = true;

        } else {
            return checkUsername = false;
        }
    }

    public boolean checkPassword(String password) {//This method is used to check if the passwork contains the required charaters.

        boolean checkPassword;
        /*
    *The Line of code below was helped obtained by: Written by:baeldung, reviewed by: Michal Aibin.(8 January,2024).[Java Check a String for Lowercase/Uppercase Letter, Special Character and Digit].
    *Avaiable at:https://www.baeldung.com/java-lowercase-uppercase-special-character-digit-regex .(Accessed date: 1 April,2026)
         */
        if (password.length() >= 8 && password.matches(".*[A-Z].*") && password.matches(".*\\d.*") && password.matches(".*[a-z].*") && password.matches(".*['~!@#$%^&*()\\-_=+\\\\|\\[{\\]};:'\",<.>/?].*")) //The method above specifies what needs to be contained in the password.
        {

            return checkPassword = true;

        } else {
            return checkPassword = false;
        }
    }

    public boolean checknum(String num) {

        String regex = "\\+27\\d{2}\\d{3}\\d{4}";
        return num != null && num.matches(regex);
        //The line of code assisted by tutor: st10441309
    }

    public String registerUser(String firstname, String lastname, String username, String password, String phoneNumber) {

        // This method checks if the username was successfully captured, if not it displays that it has been unsuccessfully captured.
        if (checkUsername(username) == false) {
            return "The username is incorrectly formatted.";
        } // This method checks if the password is succussfully captured, if not it displays that it has not.
        else if (checkPassword(password) == false) {
            return "The password does not meet the complexity requirements.";
        } else {
            return "The two above conditions have been met,and the user has been registered successfully.";
        }

    }

    /*
*This line of code was heled obtained using:
*Baeldung. (2024) Comparing Strings in Java. Available at: https://www.baeldung.com/java-compare-strings (Accessed: 13 April 2026).
     */
    public boolean login(String inputUsername, String inputPassword) {
        return inputUsername.equals(this.Username) && inputPassword.equals(this.Password);
    }
}
