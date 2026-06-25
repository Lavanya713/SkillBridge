package certificate;

import java.util.Scanner;

public class CertificateDemo {

    public static void demo(Scanner sc) {

        sc.nextLine(); // consume leftover newline

        System.out.print("Enter Student Name : ");
        String studentName = sc.nextLine();

        System.out.print("Enter Course Name : ");
        String courseName = sc.nextLine();

        System.out.println("\n========================================");
        System.out.println("         SKILLBRIDGE CERTIFICATE");
        System.out.println("========================================");
        System.out.println("This is to certify that");
        System.out.println();
        System.out.println("            " + studentName);
        System.out.println();
        System.out.println("has successfully completed the course");
        System.out.println();
        System.out.println("        " + courseName);
        System.out.println();
        System.out.println("through the SkillBridge Platform.");
        System.out.println("Congratulations!");
        System.out.println("========================================");
        System.out.println("Certificate Generated Successfully!");
    }
}