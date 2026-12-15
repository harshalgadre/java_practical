import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter book title: ");
        String title = input.nextLine();

        System.out.print("Enter book price: ");
        double price = input.nextDouble();

        System.out.print("Enter available copies: ");
        int copies = input.nextInt();

        final double GST_RATE = 0.05;

        double gst = price * GST_RATE;
        double priceWithGST = price + gst;
        double stockValue = priceWithGST * copies;

        System.out.print("Enter member type (S for student, F for faculty): ");
        char memberType = input.next().toUpperCase().charAt(0);

        System.out.print("Enter days late: ");
        int daysLate = input.nextInt();

        double discountRate = (memberType == 'F') ? 0.20 : 0.10;
        double discountAmount = priceWithGST * discountRate;

        double payableAmount = priceWithGST;
        payableAmount -= discountAmount;

        boolean inStock = copies > 0;
        boolean canIssue = inStock && daysLate == 0;
        boolean needsReminder = daysLate > 0 || !inStock;

        if (canIssue) {
            copies--;
        }

        System.out.println("\n------------- Library Bill -------------");

        System.out.printf("Book Title: %s%n", title);
        System.out.printf("Book Price: Rs. %.2f%n", price);
        System.out.printf("GST (%.0f%%): Rs. %.2f%n", GST_RATE * 100, gst);
        System.out.printf("Price With GST: Rs. %.2f%n", priceWithGST);
        System.out.printf("Stock Value: Rs. %.2f%n", stockValue);

        System.out.println("Member Type: " + memberType);
        System.out.printf("Discount: %.0f%%%n", discountRate * 100);
        System.out.printf("Discount Amount: Rs. %.2f%n", discountAmount);
        System.out.printf("Payable Amount: Rs. %.2f%n", payableAmount);

        System.out.println("In Stock: " + inStock);
        System.out.println("Can Issue: " + canIssue);
        System.out.println("Needs Reminder: " + needsReminder);
        System.out.println("Remaining Copies: " + copies);

        input.close();
    }
}
