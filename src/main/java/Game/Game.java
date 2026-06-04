package Game;

import java.util.Scanner;

public class Game {

  private static final Scanner scanner = new Scanner(System.in);

  public static void start() {
    introduction();
    askIfUserWantsToPlay();
    askPlayersAmount();
  }

  public static void introduction() {
    clearScreen();
    System.out.println("Welcome to TheEnd!");
    System.out.println("A roguelike dungeon-crawler game!\n");

    System.out.println(
        "Featuring randomly generated maps and dungeons, random items and attributes, random enemies and abilities, status effects, skills, classes, bosses, and equipment!");
  }

  public static void clearScreen() {
    System.out.println(
        "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
  }

  public static void askIfUserWantsToPlay() {
    System.out.println("Are you ready to play? (Y/N)");

    infiniteLoop:
    while (true) {
      switch (scanner.nextLine().toUpperCase()) {
        case "Y" -> {
          clearScreen();
          System.out.println("Welcome to The End! I hope you enjoy the adventure!\n");
          break infiniteLoop;
        }
        case "N" -> {
          clearScreen();
          System.out.println("Goodbye! Have a great day!\n");
          System.exit(0);
          break infiniteLoop;
        }
        default -> System.out.println("Please enter a valid option (Y/N).");
      }
    }
  }

  public static void askPlayersAmount() {
    String numOfPlayers;
    System.out.println("How many players will be playing? (1-3)");

    infiniteLoop:
    while (true) {
      numOfPlayers = scanner.nextLine();
      switch (numOfPlayers) {
        case "1" -> {
          clearScreen();
          System.out.println("Lone wolf Hopefully you make it far...");
          break infiniteLoop;
        }
        case "2", "3" -> {
          clearScreen();
          System.out.println("You have friends!");
          break infiniteLoop;
        }
        default -> System.out.println("Please enter a valid option (1-3).");
      }
    }
  }
}
