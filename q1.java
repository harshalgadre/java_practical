
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class q1 {
    public static void main(String[] args) throws IOException {

        // Constant
        final double GST_RATE = 0.05;

        // Input
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        System.out.print("Enter book title: ");
        String title = br.readLine();

        System.out.print("Enter book price: ");
        double price = Double.parseDouble(br.readLine());

        System.out.print("Enter available copies: ");
        int copies = Integer.parseInt(br.readLine());

        // Calculations
        double gst = price * GST_RATE;
        double priceWithGST = price + gst;
        double stockValue = priceWithGST * copies;

        // Output
        System.out.println("\n----- Library Bill -----");

        System.out.println("Book Title: " + title);
        System.out.printf("Book Price: Rs. %.2f%n", price);
        System.out.printf("GST (%.0f%%): Rs. %.2f%n", GST_RATE * 100, gst);
        System.out.printf("Price with GST: Rs. %.2f%n", priceWithGST);
        System.out.println("Available Copies: " + copies);
        System.out.printf("Total Stock Value: Rs. %.2f%n", stockValue);
    }
}
