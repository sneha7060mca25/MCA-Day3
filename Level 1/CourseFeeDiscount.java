public class CourseFeeDiscount {
    public static void main(String[] args) {
    
    // Declare and initialize the course fee
    double fee = 125000;

     // Declare and initialize the discount percentage
     double discountPercent = 10;

        // Calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate the final fee after applying the discount
        double finalFee = fee - discount;

        // Print the result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
    }
}