

public class Ejercicio5 {
    public static void main(String[] args) {

        int passwordLength = 10;
        boolean hasNumber = true;
        boolean hasUppercase = true;


        if (passwordLength < 8) {
            System.out.println("Security Level: Insecure");
        }

        else if (passwordLength >= 8 && hasNumber && hasUppercase) {
            System.out.println("Security Level: Strong");
        }

        else if (passwordLength >= 8 && hasNumber) {
            System.out.println("Security Level: Moderate");
        }

        else {
            System.out.println("Security Level: Standard");
        }
    }
}

