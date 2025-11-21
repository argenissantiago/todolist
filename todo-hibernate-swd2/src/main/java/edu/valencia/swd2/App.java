package edu.valencia.swd2;

import edu.valencia.swd2.entity.ToDoItem;
import edu.valencia.swd2.persistence.HibernateUtil;
import edu.valencia.swd2.repo.ToDoRepository;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        ToDoRepository repo = new ToDoRepository();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== To-Do App (Software Development II) ===");

        while (true) {
            System.out.println("\n--- To-Do App ---");
            System.out.println("1) Add item");
            System.out.println("2) Delete item");
            System.out.println("3) View items");
            System.out.println("4) Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter a to-do item: ");
                    String text = scanner.nextLine().trim();

                    if (text.isEmpty()) {
                        System.out.println("Nothing added (empty text).");
                        break;
                    }

                    Long id = repo.add(new ToDoItem(text, ""));
                    System.out.println("Added: \"" + text + "\" (id=" + id + ")");
                }

                case "2" -> {
                    List<ToDoItem> items = repo.findAll();
                    if (items.isEmpty()) {
                        System.out.println("Nothing to delete (list is empty).");
                        break;
                    }

                    System.out.println("Your To-Do Items:");
                    for (int i = 0; i < items.size(); i++) {
                        System.out.println(i + ") " + items.get(i).getTitle());
                    }

                    System.out.print("Enter the index to delete: ");
                    String s = scanner.nextLine().trim();

                    Integer idx = null;
                    try {
                        idx = Integer.parseInt(s);
                    } catch (NumberFormatException ignored) {
                    }

                    if (idx == null) {
                        System.out.println("Invalid number.");
                        break;
                    }
                    if (idx < 0 || idx >= items.size()) {
                        System.out.println("No item at index " + idx + ".");
                        break;
                    }

                    Long idToDelete = items.get(idx).getId();
                    boolean ok = repo.deleteById(idToDelete);
                    System.out.println(ok ? ("Deleted item at index " + idx + ".") : "Delete failed.");
                }

                case "3" -> {
                    List<ToDoItem> items = repo.findAll();
                    if (items.isEmpty()) {
                        System.out.println("No to-do items yet.");
                    } else {
                        System.out.println("Your To-Do Items:");
                        for (int i = 0; i < items.size(); i++) {
                            System.out.println(i + ") " + items.get(i).getTitle());
                        }
                    }
                }

                case "4" -> {
                    HibernateUtil.shutdown();
                    System.out.println("Goodbye!");
                    return;
                }

                default -> System.out.println("Please choose 1, 2, 3, or 4.");
            }
        }
    }
}
