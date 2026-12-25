import jdk.swing.interop.SwingInterOpUtils;

import java.sql.SQLOutput;
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        LibraryBook[] items=new LibraryBook[3];
        items[0]=new LibraryBook();
        items[0].setTitle("Sample A");
        items[1]=new LibraryBook("Sample B", 6 ,10);
        items[2]=new LibraryBook("Sample C", 6 ,10);

        for (int j=0 ; j<items.length ; j++){
            System.out.println(items[j]);
        }

        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            printMenu();
            choice = readInt(scanner, "Choose an option: ");
            switch(choice) {
                case 1:
                    for (LibraryBook item : items) {
                        System.out.println(item);
                    }
                    break;

                case 2: {
                    LibraryBook selected = findBookById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    int amount = readInt(scanner, "Enter amount to return: ");
                    boolean ok = selected.returnBooks(amount);
                    System.out.println(ok
                            ? "Accepted. Current avaiableCopies: " + selected.getAvailableCopies()
                            : "Rejected. Current avaiableCopies: " + selected.getAvailableCopies());
                    break;
                }

                case 3: {
                    LibraryBook selected = findBookById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    int amount = readInt(scanner, "Enter amount to borrow: ");
                    boolean ok = selected.borrowBooks(amount);
                    System.out.println(ok
                            ? "Accepted. Current avaiableCopies: " + selected.getAvailableCopies()
                            : "Rejected. Current avaiableCopies: " + selected.getAvailableCopies());
                    break;
                }

                case 4: {
                    LibraryBook selected = findBookById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    System.out.println("Avaiable copies: " + selected.getAvailableCopies());
                    break;
                }

                case 5: {
                    LibraryBook selected = findBookById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    int newLimit = readInt(scanner, "Enter new totalCopies: ");
                    int oldTotal = selected.getTotalCopies();
                    int oldAvaiable = selected.getAvailableCopies();

                    selected.setTotalCopies(newLimit);

                    if (selected.getTotalCopies() == oldTotal && selected.getAvailableCopies() == oldAvaiable) {
                        System.out.println("Rejected. State unchanged (avaiableCopies="
                                + selected.getAvailableCopies() + ", totalCopies="
                                + selected.getTotalCopies() + ")");
                    } else {
                        System.out.println("Updated. avaiableCopies="
                                + selected.getAvailableCopies() + ", totalCopies="
                                + selected.getTotalCopies());
                    }
                    break;
                }

                case 0:
                    System.out.println("Exit.");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        } while(choice!=0);
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("Menu");
        System.out.println("1. Display all objects");
        System.out.println("2. returnBooks");
        System.out.println("3. borrowBooks");
        System.out.println("4. Check avaiableCopies");
        System.out.println("5. Change totalCopies");
        System.out.println("0. Exit");
    }

    private static LibraryBook findBookById(LibraryBook[] items, Scanner scanner) {
        int searchId = readInt(scanner, "Enter book ID: ");
        LibraryBook selected = null;
        for (LibraryBook item : items) {
            if (item.getBookId() == searchId) {
                selected = item;
                break;
            }
        }
        if (selected == null) {
            System.out.println("Object not found.");
        }
        return selected;
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
        }
    }
}