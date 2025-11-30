package Java_Concert_Ticket_System;

import java.util.*;

public class UsernameChecker
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a username and confirmation: ");
        String username = sc.next();
        String usernameRepeat = sc.next();

        System.out.println("Input: \"" + username + "\" and \"" + usernameRepeat + "\"");

        System.out.println("Output:");
        System.out.println("Length 1: " + username.length());
        System.out.println("Length 2: " + usernameRepeat.length());
        System.out.println("Lengths match: " + (username.length() == usernameRepeat.length()));
        System.out.println("Strings match: " + (username.equals(usernameRepeat)));
    }
}