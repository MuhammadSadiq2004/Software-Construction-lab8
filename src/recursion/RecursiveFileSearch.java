package recursion;

import java.io.File;
import java.util.*;

/**
 * RecursiveFileSearch provides functionality to recursively search for files
 * within a directory and its subdirectories.
 *
 * Features:
 * - Recursive directory traversal
 * - Multiple file search in a single run
 * - Case-sensitive and case-insensitive search
 * - File occurrence counting
 * - Comprehensive error handling
 *
 * Specifications:
 * - Pre-condition: Directory path must be a valid string
 * - Post-condition: Returns list of all matching file paths
 * - Invariant: Search statistics are maintained for all searches
 */
public class RecursiveFileSearch {
    private boolean caseSensitive;
    private Map<String, Integer> searchStatistics;

    /**
     * Constructs a RecursiveFileSearch with specified case sensitivity.
     *
     * @param caseSensitive true for case-sensitive search, false for case-insensitive
     */
    public RecursiveFileSearch(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
        this.searchStatistics = new HashMap<>();
    }

    /**
     * Default constructor with case-sensitive search enabled.
     */
    public RecursiveFileSearch() {
        this(true);
    }

    /**
     * Searches for a file within a directory and its subdirectories.
     *
     * Specification:
     * - Pre-condition: directoryPath != null && fileName != null
     * - Post-condition: Returns list of all paths where file is found
     * - Exception: IllegalArgumentException if parameters are null
     * - Exception: RuntimeException if directory doesn't exist or is not accessible
     *
     * @param directoryPath the root directory to start the search
     * @param fileName the name of the file to search for
     * @return a list of full paths where the file was found
     * @throws IllegalArgumentException if directoryPath or fileName is null or empty
     * @throws RuntimeException if the directory doesn't exist or is not accessible
     */
    public List<String> search(String directoryPath, String fileName) {
        // Input validation
        if (directoryPath == null || directoryPath.trim().isEmpty()) {
            throw new IllegalArgumentException("Directory path cannot be null or empty");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }

        File directory = new File(directoryPath);

        // Validate directory exists
        if (!directory.exists()) {
            throw new RuntimeException("Directory does not exist: " + directoryPath);
        }

        // Validate it's a directory
        if (!directory.isDirectory()) {
            throw new RuntimeException("Path is not a directory: " + directoryPath);
        }

        // Validate read permissions
        if (!directory.canRead()) {
            throw new RuntimeException("Cannot read directory: " + directoryPath);
        }

        List<String> results = new ArrayList<>();
        searchRecursive(directory, fileName, results);

        // Update statistics
        searchStatistics.put(fileName, results.size());

        return results;
    }

    /**
     * Recursive helper method to search for files.
     *
     * Algorithm:
     * 1. Base case: If directory is null or not readable, return
     * 2. Iterate through all files and subdirectories
     * 3. If entry is a file and matches the search criteria, add to results
     * 4. If entry is a directory, recursively search it
     *
     * @param directory the current directory being searched
     * @param fileName the file name to search for
     * @param results the list to accumulate found file paths
     */
    private void searchRecursive(File directory, String fileName, List<String> results) {
        // Base case: directory is not readable or null
        if (directory == null || !directory.canRead()) {
            return;
        }

        try {
            File[] files = directory.listFiles();

            // Handle case where listFiles() returns null (permission denied or I/O error)
            if (files == null) {
                return;
            }

            // Iterate through all files and subdirectories
            for (File file : files) {
                try {
                    if (file.isFile()) {
                        // Check if file name matches
                        if (matchesFileName(file.getName(), fileName)) {
                            results.add(file.getAbsolutePath());
                        }
                    } else if (file.isDirectory()) {
                        // Recursively search subdirectory
                        searchRecursive(file, fileName, results);
                    }
                } catch (SecurityException e) {
                    // Skip files/directories that cannot be accessed
                    System.err.println("Access denied: " + file.getPath());
                }
            }
        } catch (SecurityException e) {
            // Handle security exceptions at directory level
            System.err.println("Cannot access directory: " + directory.getPath());
        }
    }

    /**
     * Checks if a file name matches the search criteria based on case sensitivity.
     *
     * @param actualFileName the actual file name to check
     * @param searchFileName the file name being searched for
     * @return true if the names match, false otherwise
     */
    private boolean matchesFileName(String actualFileName, String searchFileName) {
        if (caseSensitive) {
            return actualFileName.equals(searchFileName);
        } else {
            return actualFileName.equalsIgnoreCase(searchFileName);
        }
    }

    /**
     * Searches for multiple files in a single run.
     *
     * Specification:
     * - Pre-condition: directoryPath != null && fileNames != null && fileNames.length > 0
     * - Post-condition: Returns map with file names as keys and lists of paths as values
     *
     * @param directoryPath the root directory to start the search
     * @param fileNames array of file names to search for
     * @return a map where keys are file names and values are lists of found paths
     * @throws IllegalArgumentException if parameters are invalid
     */
    public Map<String, List<String>> searchMultiple(String directoryPath, String... fileNames) {
        if (fileNames == null || fileNames.length == 0) {
            throw new IllegalArgumentException("File names array cannot be null or empty");
        }

        Map<String, List<String>> results = new HashMap<>();

        for (String fileName : fileNames) {
            if (fileName != null && !fileName.trim().isEmpty()) {
                List<String> foundPaths = search(directoryPath, fileName);
                results.put(fileName, foundPaths);
            }
        }

        return results;
    }

    /**
     * Returns the count of occurrences for a specific file from the last search.
     *
     * @param fileName the name of the file
     * @return the number of times the file was found, or 0 if not searched
     */
    public int getFileCount(String fileName) {
        return searchStatistics.getOrDefault(fileName, 0);
    }

    /**
     * Returns all search statistics.
     *
     * @return a map of file names to their occurrence counts
     */
    public Map<String, Integer> getSearchStatistics() {
        return new HashMap<>(searchStatistics);
    }

    /**
     * Clears the search statistics.
     */
    public void clearStatistics() {
        searchStatistics.clear();
    }

    /**
     * Sets the case sensitivity for searches.
     *
     * @param caseSensitive true for case-sensitive, false for case-insensitive
     */
    public void setCaseSensitive(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }

    /**
     * Gets the current case sensitivity setting.
     *
     * @return true if case-sensitive, false otherwise
     */
    public boolean isCaseSensitive() {
        return caseSensitive;
    }

    /**
     * Counts the total number of files in a directory tree.
     *
     * Specification:
     * - Pre-condition: directoryPath != null
     * - Post-condition: Returns non-negative count of all files
     *
     * @param directoryPath the root directory
     * @return the total number of files in the directory tree
     */
    public int countTotalFiles(String directoryPath) {
        if (directoryPath == null || directoryPath.trim().isEmpty()) {
            throw new IllegalArgumentException("Directory path cannot be null or empty");
        }

        File directory = new File(directoryPath);
        if (!directory.exists() || !directory.isDirectory()) {
            return 0;
        }

        return countFilesRecursive(directory);
    }

    /**
     * Recursive helper to count files.
     *
     * @param directory the directory to count files in
     * @return the number of files
     */
    private int countFilesRecursive(File directory) {
        int count = 0;

        if (directory == null || !directory.canRead()) {
            return 0;
        }

        try {
            File[] files = directory.listFiles();
            if (files == null) {
                return 0;
            }

            for (File file : files) {
                try {
                    if (file.isFile()) {
                        count++;
                    } else if (file.isDirectory()) {
                        count += countFilesRecursive(file);
                    }
                } catch (SecurityException e) {
                    // Skip inaccessible files
                }
            }
        } catch (SecurityException e) {
            // Skip inaccessible directories
        }

        return count;
    }
}
