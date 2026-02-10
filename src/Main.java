import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("MadLibs Lab1 For Fun");
        System.out.println();

        // Read in 7 Nouns from user
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please give me a noun: ");
        String noun1 = scanner.nextLine();
        System.out.println("noun1 value: " + noun1);

        System.out.println("Please give me another noun: ");
        String noun2 = scanner.nextLine();
        System.out.println("noun2 value: " + noun2);

        // Get 7 Verbs
        System.out.println("Please give me a verb: ");
        String verb1 = scanner.nextLine();
        System.out.println("verb1 is: " + verb1);

        // Get 7 Adjectives
        System.out.println("Please give me an adjective: ");
        String adjective1 = scanner.nextLine();
        System.out.println("adjective 1 is: " + adjective1);

        // Create the MadLib now
        System.out.println("One day, a(n) " + adjective1 + " explorer decided to venture into the " + noun1 + " to find lost treasure.");
        System.out.println("They began to " + verb1 + " through the (Adjective 2) vines, carrying a heavy " + noun2 + ".");
        System.out.println("Suddenly, they had to (Verb 2) because a(n) (Adjective 3) monkey started to (Verb 3) at them from a nearby (Noun 3).");
        System.out.println("The explorer felt (Adjective 4) and tried to (Verb 4) away, but their (Noun 4) got stuck in the mud.");
        System.out.println("They used a(n) (Adjective 5) stick to (Verb 5) it out.");
        System.out.println("Just then, a(n) (Adjective 6) tiger appeared near a(n) (Noun 5) and began to (Verb 6) loudly.");
        System.out.println("The explorer grabbed their (Noun 6) and decided to (Verb 7) toward the (Adjective 7) river.");
        System.out.println("Finally, they reached a hidden (Noun 7) and celebrated their narrow escape!");
    }
}