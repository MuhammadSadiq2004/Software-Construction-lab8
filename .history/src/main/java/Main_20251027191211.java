import java.util.*;

/**
 * Main entry point for Lab 7 tasks.
 * Provides a menu-driven interface to execute Task 1 (Recursive File Search)
 * and Task 2 (String Permutations).
 *
 * @author Lab 7
 * @version 1.0
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("  Software Construction Lab 7 - Recursive Programs");
        System.out.println("=================================================\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    runTask1();
                    break;
                case 2:
                    runTask2();
                    break;
                case 3:
                    System.out.println("\nExiting program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    /**
     * Displays the main menu options.
     */
    private static void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Task 1: Recursive File Search");
        System.out.println("2. Task 2: String Permutations");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Reads and validates the user's menu choice.
     *
     * @return the menu choice as an integer
     */
    private static int getMenuChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Executes Task 1: Recursive File Search
     * Allows users to search for files in a directory recursively.
     */
    private static void runTask1() {
        System.out.println("\n========================================");
        System.out.println("  Task 1: Recursive File Search");
        System.out.println("========================================");

        System.out.print("\nEnter directory path to search: ");
        String directoryPath = scanner.nextLine().trim();

        System.out.print("Enter file name(s) to search (comma-separated for multiple): ");
        String fileNamesInput = scanner.nextLine().trim();
        String[] fileNames = fileNamesInput.split(",");

        // Trim whitespace from each file name
        for (int i = 0; i < fileNames.length; i++) {
            fileNames[i] = fileNames[i].trim();
        }

        System.out.print("Case-sensitive search? (yes/no): ");
        String caseSensitiveInput = scanner.nextLine().trim().toLowerCase();
        boolean caseSensitive = caseSensitiveInput.equals("yes") || caseSensitiveInput.equals("y");

        RecursiveFileSearch fileSearch = new RecursiveFileSearch(caseSensitive);

        System.out.println("\nSearching...\n");

        for (String fileName : fileNames) {
            if (fileName.isEmpty()) continue;

            System.out.println("--- Searching for: " + fileName + " ---");
            List<String> results = fileSearch.search(directoryPath, fileName);

            if (results.isEmpty()) {
                System.out.println("File '" + fileName + "' not found in the directory tree.");
            } else {
                System.out.println("Found " + results.size() + " occurrence(s) of '" + fileName + "':");
                for (String path : results) {
                    System.out.println("  -> " + path);
                }
            }
            System.out.println();
        }

        // Display statistics
        Map<String, Integer> stats = fileSearch.getSearchStatistics();
        System.out.println("--- Search Statistics ---");
        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " occurrence(s)");
        }
    }

    /**
     * Executes Task 2: String Permutations
     * Generates all permutations of a given string.
     */
    private static void runTask2() {
        System.out.println("\n========================================");
        System.out.println("  Task 2: String Permutations");
        System.out.println("========================================");

        System.out.print("\nEnter a string to generate permutations: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Error: Input string cannot be empty.");
            return;
        }

        System.out.print("Exclude duplicate permutations? (yes/no): ");
        String excludeDuplicates = scanner.nextLine().trim().toLowerCase();
        boolean unique = excludeDuplicates.equals("yes") || excludeDuplicates.equals("y");

        System.out.print("Use recursive algorithm? (yes/no): ");
        String useRecursive = scanner.nextLine().trim().toLowerCase();
        boolean recursive = useRecursive.equals("yes") || useRecursive.equals("y");

        StringPermutations permutations = new StringPermutations();

        System.out.println("\nGenerating permutations...\n");

        long startTime = System.nanoTime();
        List<String> results;

        if (recursive) {
            results = permutations.generatePermutationsRecursive(input, unique);
            System.out.println("Algorithm used: RECURSIVE");
        } else {
            results = permutations.generatePermutationsIterative(input, unique);
            System.out.println("Algorithm used: ITERATIVE");
        }

        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;

        System.out.println("Total permutations: " + results.size());
        System.out.println("Execution time: " + String.format("%.3f", executionTime) + " ms\n");

        if (results.size() <= 120) {
            System.out.println("--- Permutations ---");
            int count = 0;
            for (String perm : results) {
                System.out.print(perm + "  ");
                count++;
                if (count % 10 == 0) {
                    System.out.println();
                }
            }
            System.out.println();
        } else {
            System.out.println("(Too many permutations to display. Showing first 100)");
            System.out.println("--- First 100 Permutations ---");
            for (int i = 0; i < 100; i++) {
                System.out.print(results.get(i) + "  ");
                if ((i + 1) % 10 == 0) {
                    System.out.println();
                }
            }
            System.out.println("\n... and " + (results.size() - 100) + " more");
        }

        // Time complexity analysis
        System.out.println("\n--- Time Complexity Analysis ---");
        System.out.println("String length: " + input.length());
        System.out.println("Theoretical complexity: O(n! * n) for both recursive and iterative");
        System.out.println("Actual execution time: " + String.format("%.3f", executionTime) + " ms");

        if (input.length() <= 10) {
            System.out.println("\nFor comparison, let's measure the other algorithm:");
            long startTime2 = System.nanoTime();
            List<String> results2;
            if (recursive) {
                results2 = permutations.generatePermutationsIterative(input, unique);
                System.out.println("Iterative execution time: " +
                    String.format("%.3f", (System.nanoTime() - startTime2) / 1_000_000.0) + " ms");
            } else {
                results2 = permutations.generatePermutationsRecursive(input, unique);
                System.out.println("Recursive execution time: " +
                    String.format("%.3f", (System.nanoTime() - startTime2) / 1_000_000.0) + " ms");
            }
        }
    }
}
