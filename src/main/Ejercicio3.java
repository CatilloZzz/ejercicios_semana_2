public class Ejercicio3 {
    public static void main(String[] args) {
        String cardRarity = "Epic";

        int startingLevel = switch (cardRarity) {
            case "Common" -> 1;
            case "Rare" -> 3;
            case "Epic" -> 6;
            case "Legendary" -> 9;
            default -> 0;
        };

        System.out.println("Starting Level: " + startingLevel);
    }
}