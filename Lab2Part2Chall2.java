import java.util.Scanner;
/**
 * This is my first java app using Scanner methods. It will ask the user
 * for their first, middle and last name.
 * 
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/17/2026 (Amelia Durand, v1.0)
 * @version v1.0
 */
public class Lab2Part2Chall2
{
    public static void main(String[] args)
    {
        String firstName, middleName, lastName;
        char firstInit, middleInit, lastInit;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        firstName = keyboard.next();

        System.out.print("Enter your middle name: ");
        middleName = keyboard.next();

        System.out.print("Enter your last name: ");
        lastName = keyboard.next();

        firstInit = firstName.charAt(0);
        middleInit = middleName.charAt(0);
        lastInit = lastName.charAt(0);

        System.out.println("My name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstInit + middleInit + lastInit);
    }
}
