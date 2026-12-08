import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        System.out.println("1. Length: " + email.length());

        int pos = email.indexOf("@");

        String username = email.substring(0, pos);
        String domain = email.substring(pos + 1);

        System.out.println("2. Username: " + username);

        System.out.println("3. Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Does not belong to BMSCE");

        System.out.println("4. Lowercase: " + email.toLowerCase());

        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("6. Valid domain ending");
        else
            System.out.println("6. Invalid domain ending");

        System.out.println("7. Updated email: " +
                email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        System.out.print("Enter sequence to search: ");
        String search = sc.nextLine();

        if (email.contains(search))
            System.out.println("8. Sequence found");
        else
            System.out.println("8. Sequence not found");

        System.out.println("9. Trimmed email: " + email.trim());

        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("10. Both emails are identical");
        else
            System.out.println("10. Emails are different");

        sc.close();
    }
}

