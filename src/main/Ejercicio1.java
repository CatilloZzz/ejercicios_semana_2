public class Ejercicio1 {
    public static void main(String[] args) {
        double weight = 8.0;
        double distance = 15.0;
        boolean isFragile = true;

        // Replaced "and" with "&&"
        if (weight > 50 && distance > 100) {
            System.out.println("Recommended Method: Heavy Freight");
        }
        else if (weight < 50 && isFragile) {
            System.out.println("Recommended Method: Premium Shipping");
        }
        else if (weight < 10 && distance < 20) {
            System.out.println("Recommended Method: Drone Delivery");
        }
        else {
            System.out.println("Recommended Method: Standard Shipping");
        }
    }
}
