// Part 1 submission
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
import java.util.Scanner;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();

        // --- REGISTRATION ---
        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cell phone number: ");
        String phone = input.nextLine();

        String registrationMessage = login.registerUser(username, password, phone);
        System.out.println(registrationMessage);

        // --- LOGIN ---
        System.out.print("Enter username to login: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password to login: ");
        String loginPass = input.nextLine();

        boolean loginStatus = login.loginUser(loginUser, loginPass, username, password);
        System.out.println(login.returnLoginStatus(loginStatus, username));
    }
}
