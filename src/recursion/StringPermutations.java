package recursion;

import java.util.*;

/**
 * StringPermutations generates all permutations of a given string using both
 * recursive and iterative algorithms.
 *
 * Features:
 * - Recursive permutation generation
 * - Iterative permutation generation
 * - Option to include or exclude duplicate permutations
 * - Performance comparison between algorithms
 *
 * Time Complexity Analysis:
 * - Both recursive and iterative: O(n! * n)
 *   where n is the length of the string
 * - Space Complexity: O(n! * n) for storing all permutations
 *
 * Specifications:
 * - Pre-condition: Input string must not be null
 * - Post-condition: Returns list of all permutations
 * - Invariant: Number of unique permutations = n! / (duplicates!)
 */
public class StringPermutations {

    /**
     * Generates all permutations of a string using a recursive algorithm.
     *
     * Algorithm:
     * 1. Base case: If string has length 1 or 0, return it as the only permutation
     * 2. Recursive case: For each character, fix it and permute the rest
     * 3. Combine fixed character with all permutations of remaining characters
     *
     * Specification:
     * - Pre-condition: input != null
     * - Post-condition: Returns list containing all permutations
     * - Time Complexity: O(n! * n)
     * - Space Complexity: O(n! * n)
     *
     * @param input the string to permute
     * @param unique if true, removes duplicate permutations
     * @return list of all permutations
     * @throws IllegalArgumentException if input is null
     */
    public List<String> generatePermutationsRecursive(String input, boolean unique) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }

        List<String> result = new ArrayList<>();

        if (input.isEmpty()) {
            result.add("");
            return result;
        }

        // Use helper method for recursion
        permuteRecursive("", input, result);

        // Remove duplicates if requested
        if (unique) {
            return removeDuplicates(result);
        }

        return result;
    }

    /**
     * Recursive helper method to generate permutations.
     *
     * Algorithm:
     * 1. Base case: If remaining string is empty, add prefix to results
     * 2. Recursive case: For each character in remaining string:
     *    - Add it to prefix
     *    - Recursively permute the rest
     *    - Backtrack by removing the character
     *
     * @param prefix the current permutation being built
     * @param remaining the remaining characters to permute
     * @param result the list to store completed permutations
     */
    private void permuteRecursive(String prefix, String remaining, List<String> result) {
        int n = remaining.length();

        // Base case: no more characters to permute
        if (n == 0) {
            result.add(prefix);
            return;
        }

        // Recursive case: try each character as the next in the permutation
        for (int i = 0; i < n; i++) {
            // Fix character at position i
            char fixedChar = remaining.charAt(i);

            // Create new remaining string without the fixed character
            String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);

            // Recursively permute with fixed character added to prefix
            permuteRecursive(prefix + fixedChar, newRemaining, result);
        }
    }

    /**
     * Alternative recursive implementation using swapping approach.
     *
     * @param input the string to permute
     * @param unique if true, removes duplicate permutations
     * @return list of all permutations
     * @throws IllegalArgumentException if input is null
     */
    public List<String> generatePermutationsRecursiveSwap(String input, boolean unique) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }

        List<String> result = new ArrayList<>();

        if (input.isEmpty()) {
            result.add("");
            return result;
        }

        char[] chars = input.toCharArray();
        permuteSwap(chars, 0, result);

        if (unique) {
            return removeDuplicates(result);
        }

        return result;
    }

    /**
     * Recursive helper using character swapping.
     *
     * @param chars the character array
     * @param index the current index being fixed
     * @param result the list to store permutations
     */
    private void permuteSwap(char[] chars, int index, List<String> result) {
        // Base case: reached the end
        if (index == chars.length - 1) {
            result.add(new String(chars));
            return;
        }

        // Try swapping current position with each subsequent position
        for (int i = index; i < chars.length; i++) {
            // Swap
            swap(chars, index, i);

            // Recursively permute the rest
            permuteSwap(chars, index + 1, result);

            // Backtrack (swap back)
            swap(chars, index, i);
        }
    }

    /**
     * Swaps two characters in an array.
     *
     * @param chars the character array
     * @param i first index
     * @param j second index
     */
    private void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }

    /**
     * Generates all permutations using an iterative algorithm.
     *
     * Algorithm: Uses Heap's algorithm (iterative version)
     * 1. Start with the original string
     * 2. Generate permutations by systematically swapping elements
     * 3. Use a stack to simulate recursion
     *
     * Specification:
     * - Pre-condition: input != null
     * - Post-condition: Returns list containing all permutations
     * - Time Complexity: O(n! * n)
     * - Space Complexity: O(n! * n)
     *
     * @param input the string to permute
     * @param unique if true, removes duplicate permutations
     * @return list of all permutations
     * @throws IllegalArgumentException if input is null
     */
    public List<String> generatePermutationsIterative(String input, boolean unique) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }

        List<String> result = new ArrayList<>();

        if (input.isEmpty()) {
            result.add("");
            return result;
        }

        // Convert to character array for easier manipulation
        char[] chars = input.toCharArray();
        int n = chars.length;

        // Add initial permutation
        result.add(new String(chars));

        // Control array for Heap's algorithm
        int[] control = new int[n];
        Arrays.fill(control, 0);

        int i = 0;
        while (i < n) {
            if (control[i] < i) {
                // Swap based on whether i is even or odd
                if (i % 2 == 0) {
                    swap(chars, 0, i);
                } else {
                    swap(chars, control[i], i);
                }

                // Add the new permutation
                result.add(new String(chars));

                // Increment control and reset i
                control[i]++;
                i = 0;
            } else {
                // Reset control and increment i
                control[i] = 0;
                i++;
            }
        }

        if (unique) {
            return removeDuplicates(result);
        }

        return result;
    }

    /**
     * Alternative iterative implementation using lexicographic ordering.
     *
     * Algorithm:
     * 1. Start with sorted string
     * 2. Generate next lexicographic permutation
     * 3. Repeat until no more permutations
     *
     * @param input the string to permute
     * @param unique if true, removes duplicate permutations
     * @return list of all permutations
     */
    public List<String> generatePermutationsLexicographic(String input, boolean unique) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }

        List<String> result = new ArrayList<>();

        if (input.isEmpty()) {
            result.add("");
            return result;
        }

        // Sort the input for lexicographic order
        char[] chars = input.toCharArray();
        Arrays.sort(chars);

        result.add(new String(chars));

        // Generate permutations in lexicographic order
        while (nextPermutation(chars)) {
            result.add(new String(chars));
        }

        if (unique) {
            return removeDuplicates(result);
        }

        return result;
    }

    /**
     * Generates the next lexicographic permutation.
     *
     * Algorithm:
     * 1. Find the largest index i such that chars[i] < chars[i+1]
     * 2. If no such index exists, we're done (last permutation)
     * 3. Find the largest index j > i such that chars[i] < chars[j]
     * 4. Swap chars[i] and chars[j]
     * 5. Reverse the sequence from chars[i+1] to end
     *
     * @param chars the character array
     * @return true if next permutation was generated, false if at last permutation
     */
    private boolean nextPermutation(char[] chars) {
        // Find the largest index i such that chars[i] < chars[i+1]
        int i = chars.length - 2;
        while (i >= 0 && chars[i] >= chars[i + 1]) {
            i--;
        }

        // If no such index, we're at the last permutation
        if (i < 0) {
            return false;
        }

        // Find the largest index j > i such that chars[i] < chars[j]
        int j = chars.length - 1;
        while (chars[i] >= chars[j]) {
            j--;
        }

        // Swap
        swap(chars, i, j);

        // Reverse the sequence from i+1 to end
        reverse(chars, i + 1, chars.length - 1);

        return true;
    }

    /**
     * Reverses a portion of a character array.
     *
     * @param chars the character array
     * @param start start index (inclusive)
     * @param end end index (inclusive)
     */
    private void reverse(char[] chars, int start, int end) {
        while (start < end) {
            swap(chars, start, end);
            start++;
            end--;
        }
    }

    /**
     * Removes duplicate strings from a list.
     *
     * @param list the list potentially containing duplicates
     * @return a new list with duplicates removed
     */
    private List<String> removeDuplicates(List<String> list) {
        // Use LinkedHashSet to maintain order while removing duplicates
        Set<String> set = new LinkedHashSet<>(list);
        return new ArrayList<>(set);
    }

    /**
     * Calculates the theoretical number of permutations.
     *
     * For a string of length n with no duplicates: n!
     * For a string with duplicates: n! / (n1! * n2! * ... * nk!)
     * where n1, n2, ..., nk are the frequencies of duplicate characters
     *
     * @param input the input string
     * @param unique if true, calculates unique permutations
     * @return the number of expected permutations
     */
    public long calculateExpectedPermutations(String input, boolean unique) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        int n = input.length();

        if (!unique) {
            return factorial(n);
        }

        // Calculate unique permutations considering duplicates
        Map<Character, Integer> charFrequency = new HashMap<>();
        for (char c : input.toCharArray()) {
            charFrequency.put(c, charFrequency.getOrDefault(c, 0) + 1);
        }

        long numerator = factorial(n);
        long denominator = 1;

        for (int freq : charFrequency.values()) {
            denominator *= factorial(freq);
        }

        return numerator / denominator;
    }

    /**
     * Calculates factorial of n.
     *
     * @param n the number
     * @return n!
     */
    private long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /**
     * Validates if a string is a permutation of another string.
     *
     * @param original the original string
     * @param permutation the potential permutation
     * @return true if permutation is a valid permutation of original
     */
    public boolean isValidPermutation(String original, String permutation) {
        if (original == null || permutation == null) {
            return false;
        }

        if (original.length() != permutation.length()) {
            return false;
        }

        char[] chars1 = original.toCharArray();
        char[] chars2 = permutation.toCharArray();

        Arrays.sort(chars1);
        Arrays.sort(chars2);

        return Arrays.equals(chars1, chars2);
    }
}
