import java.util.ArrayList;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        boolean quit = false;

        do{

            displayItem(list);

            System.out.println("\nA - add" + "\nD - delete" + "\nI - Insert" + "\nP - Print" + "\nQ - quit");

            String choice = SafeInput.getRegExString(in, "\nWhat do you want to do?", "[AaDdIiPpQq]");
            choice = choice.toUpperCase();

            switch (choice) {

                case "A": addItem(in, list); break;

                case "D": deleteItem(in, list); break;

                case "I": insertItem(in, list); break;

                case "P": displayItem(list); break;

                case "Q": quit = quitProgram(in); break;

            }
        }
        while(!quit);
    }

    private static void addItem(Scanner in, ArrayList<String> list) {
        list.add(SafeInput.getNonZeroLenString(in, "Add a menu"));
    }

    private static void deleteItem(Scanner in, ArrayList<String> list) {
        if(list.isEmpty()){
            System.out.println("List is empty, nothing to delete");
        }
        else {
            //start from 1 to the numbers of item on the list so it is easy for a human to read
            int number = SafeInput.getRangedInt(in, "which item do you want to remove?", 1, list.size());
            list.remove(number - 1); //-1 to change to index position
        }
    }

    private static void insertItem(Scanner in, ArrayList<String> list){
        int number = SafeInput.getRangedInt(in,"Enter the location you want to insert the item", 1, list.size());
        list.add(number - 1, SafeInput.getNonZeroLenString(in,"What do you want to add?"));
    }

    private static void displayItem(ArrayList<String> list){
        System.out.println("Menu:");
        if(list.isEmpty()){  //so the program doesn't break if the list is empty
            System.out.println("The menu is empty");
        }
        else {
            for (int i = 0; i < list.size(); i++) {
                //Prints the list line by line and adds the item number in front
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    private static boolean quitProgram(Scanner in){
        return SafeInput.getYNConfirm(in, "Are you sure you are done?");
    }
}
