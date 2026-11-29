import java.util.Scanner;

public class problem4 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of hrs worked: ");
        double hrs = sc.nextDouble();
        System.out.println("Enter hourly rate: ");
        double rate = sc.nextDouble();
        double grossPay;

        if(hrs <= 40)
        {
            grossPay = hrs * rate;
        }
        else
        {
            double extraHrs = hrs - 40;
            grossPay = (40 * rate) + (extraHrs * rate * 1.5);
        }
        System.out.printf("Gross pay = %f%n", grossPay);
        sc.close();
    }
}
