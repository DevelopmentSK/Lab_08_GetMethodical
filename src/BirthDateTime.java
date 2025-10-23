import java.util.Scanner;

public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangedInt(in, "Enter birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(in, "Enter birth month", 1, 12);

        int dayLow = 1;
        int dayHigh = 31;

        switch (month)
        {
            case 2:
                dayHigh = 29;
                break;
            case 4: case 6: case 9: case 11:
            dayHigh = 30;
            break;
            default:
                dayHigh = 31;
                break;
        }

        int day = SafeInput.getRangedInt(in, "Enter birth day", dayLow, dayHigh);
        int hour = SafeInput.getRangedInt(in, "Enter birth hour (1-24)", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter birth minute (1-59)", 1, 59);

        System.out.printf("\nDOB: %04d-%02d-%02d %02d:%02d\n", year, month, day, hour, minute);
    }
}
