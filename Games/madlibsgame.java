import java.util.Scanner;

public class madlibsgame {
    public static void main(String[] args) {
        // MAD LIBS Game
      Scanner scanner = new Scanner(System.in);
      String adjective1;
      String noun;
      String adjective2;
      String verb1;
      String adjective3;

      System.out.print("Enter an adjective1 (description): ");
      adjective1 = scanner.nextLine();
      System.out.print("Enter an noun(normal or person): ");
      noun = scanner.nextLine();
      System.out.print("Enter an adjective(description): ");
      adjective2 = scanner.nextLine();
      System.out.print("Enter a verb end with -ing (action): ");
      verb1 = scanner.nextLine();
      System.out.print("Enter an adjective(description): ");
      adjective3 = scanner.nextLine();
      
      System.out.println("\nToday I went to a " + adjective1 + "Zoo.");
      System.out.print("In an exhibit, I saw a " + noun + ".");
      System.out.print(noun + " was " + adjective2 + " and " + verb1 + "!");
      System.out.print(" I was " + adjective3 + "!");

      scanner.close();
    }
}
