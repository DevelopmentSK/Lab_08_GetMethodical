import java.util.Scanner;

public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("Testing getNonZeroLenString");
        String name = SafeInput.getNonZeroLenString(in, "Enter your name");

        System.out.println("\nTesting getInt");
        int anyInt = SafeInput.getInt(in, "Enter an integer");

        System.out.println("\nTesting getDouble");
        double anyDouble = SafeInput.getDouble(in, "Enter a double");

        System.out.println("\nTesting getRangedInt");
        int month = SafeInput.getRangedInt(in, "Enter month", 1, 12);

        System.out.println("\nTesting getRangedDouble");
        double price = SafeInput.getRangedDouble(in, "Enter price", 0.5, 10.0);

        System.out.println("\nTesting getYNConfirm");
        boolean yn = SafeInput.getYNConfirm(in, "Do you want more tests?");

        System.out.println("\nTesting getRegExString (SSN)");
        String ssn = SafeInput.getRegExString(in, "Enter SSN (###-##-####)", "^\\d{3}-\\d{2}-\\d{4}$");

        System.out.println("\nTesting prettyHeader");
        SafeInput.prettyHeader("Pretty Header Test");

        System.out.println("\nSummary of inputs:");
        System.out.println("Name: " + name);
        System.out.println("Int: " + anyInt);
        System.out.println("Double: " + anyDouble);
        System.out.println("Month: " + month);
        System.out.println("Price: " + price);
        System.out.println("YN: " + yn);
        System.out.println("SSN: " + ssn);
    }
}
