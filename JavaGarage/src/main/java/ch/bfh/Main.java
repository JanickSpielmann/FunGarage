package ch.bfh;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello World");

        System.out.println("Oppening User Interface...");

    }

    private static void runner() {
        while (true) {
            System.out.println("Running...");

            UserInterface ui = new UserInterface();
            ui.printMenu();
            ui.selectOption();

        }
    }

}