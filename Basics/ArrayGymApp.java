package Basics;
import java.util.Scanner;


public class ArrayGymApp {
    public static boolean login(Scanner sc) {
        String username = "Rim";
        String password = "1234";
        sc.nextLine(); // consume leftover newline if needed
        System.out.print("👤 Enter username: ");
        String userInput = sc.nextLine();

        System.out.print("🔒 Enter password: ");
        String passInput = sc.nextLine();

        if (userInput.equals(username) && passInput.equals(password)) {
            System.out.println("\u001B[32m✅ Login successful!\u001B[0m\n");
            return true;
        } else {
            System.out.println("\u001B[31m❌ Login failed! Try again.\u001B[0m\n");
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayGym gym = new ArrayGym(100);
        while (!login(sc)) {
            System.out.println("🔁 Retrying login...\n");
        }


        int choice;
        System.out.println("🏋️ Welcome to ArrayGym Setup!");
        System.out.print("Enter number of initial elements: ");
        int initialSize = sc.nextInt();
        System.out.println("Enter Array elements:");
        int[] values = new int[initialSize];
        for (int i = 0; i < initialSize; i++) {
            values[i] = sc.nextInt();
        }
        gym.storeElements(values);


        do {
            System.out.println("Welcome to ArrayGym");
            System.out.println("1.Display Array");
            System.out.println("2.Insert Element");
            System.out.println("3.Delete Element");
            System.out.println("4.Update Element");
            System.out.println("5.Split Array");
            System.out.println("6.Linear Search");
            System.out.println("7.Binary Search");
            System.out.println("8.Challenege Corner");
            System.out.println("9.Exit");
            System.out.println("Choose your workout:");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    gym.displayArray();
                    break;
                case 2: {
                    System.out.println("Enter valut to insert:");
                    int val = sc.nextInt();
                    System.out.println("Enetr position: ");
                    int pos = sc.nextInt();
                    gym.insert(val, pos);
                    break;
                }
                case 3: {
                    System.out.println("Enetr posistion to delete:");
                    int pos = sc.nextInt();
                    gym.delete(pos);
                    break;
                }
                case 4: {
                    System.out.println("Enetr position to update:");
                    int pos = sc.nextInt();
                    System.out.println("Enter new value:");
                    int val = sc.nextInt();
                    gym.update(pos, val);
                    break;
                }
                case 5: {
                    System.out.println("Enter divider rule:");
                    int divider = sc.nextInt();
                    gym.splitArray(divider);
                    break;
                }
                case 6: {
                    System.out.println("Enter value to search(Linear):");
                    int val = sc.nextInt();
                    gym.LinearSearch(val);
                    break;
                }
                case 7: {
                    System.out.println("enter value to search(Binary):");
                    int val = sc.nextInt();
                    gym.BinarySearch(val);
                    break;
                }
                case 8: {
                    System.out.println("Lets Reverse the Array:");
                    gym.reverseArray();
                    break;
                }
                case 9:
                    System.out.println("Exiting ArrayGym.See you all next session!");
                    break;
                default:
                    System.out.println("Invalid choice.Try again!");
                    break;
            }
        }
        while (choice != 9);
        sc.close();
    }
}


