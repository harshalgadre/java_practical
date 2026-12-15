import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the title of the book: ");
        String title = input.nextLine();

        System.out.print("Enter the price of the book: ");
        double price = input.nextDouble();

        System.out.print("Enter the number of copies: ");
        int copies = input.nextInt();
        input.nextLine();

        final double gstRate = 0.05;
        double totalPrice = price * copies;
        double gstAmount = totalPrice * gstRate;
        double priceWithGst = totalPrice + gstAmount;

        System.out.print("Enter the member type (S for student, T for teacher, O for others): ");
        String memberInput = input.nextLine().trim();
        char memberType = memberInput.isEmpty()
                ? 'O'
                : Character.toUpperCase(memberInput.charAt(0));

        System.out.print("Enter if the book is late (true or false): ");
        boolean isLate = input.nextBoolean();

        double discountRate = 0.0;
        if (memberType == 'S') {
            discountRate = 0.10;
        } else if (memberType == 'T') {
            discountRate = 0.20;
        }

        double discountAmount = priceWithGst * discountRate;
        double amountAfterDiscount = priceWithGst - discountAmount;

        System.out.println("\n------------- Bill Details ----------------");
        System.out.printf("Book Title: %s%n", title);
        System.out.printf("Total Price: %.2f%n", totalPrice);
        System.out.printf("GST Amount: %.2f%n", gstAmount);
        System.out.printf("Price With GST: %.2f%n", priceWithGst);
        System.out.printf("Discount Amount: %.2f%n", discountAmount);
        System.out.printf("Amount After Discount: %.2f%n", amountAfterDiscount);

        double fineAmount = 0.0;
        if (isLate) {
            System.out.print("Enter number of days late: ");
            int daysLate = input.nextInt();

            if (daysLate > 0) {
                int weeks = daysLate / 7;
                int days = daysLate % 7;
                System.out.printf("Book is late by %d week(s) and %d day(s)%n", weeks, days);

                fineAmount = daysLate * 2.0;
                if (fineAmount > price) {
                    fineAmount = price;
                }
                System.out.printf("Fine Amount: %.2f%n", fineAmount);
            } else {
                System.out.println("Number of days late must be positive.");
            }
        } else {
            System.out.println("Book issued on time, no fine.");
        }

        double amountDue = amountAfterDiscount + fineAmount;
        System.out.printf("Amount Due: %.2f%n", amountDue);
        System.out.println("Thank you for using our library services.");

        input.close();
    }
}
