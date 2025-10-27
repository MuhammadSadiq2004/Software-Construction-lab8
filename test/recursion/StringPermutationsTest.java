package recursion;

import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive JUnit 5 test suite for StringPermutations class.
 * Tests cover base cases, recursive operations, iterative operations,
 * edge cases, and performance comparisons.
 *
 * SPECIFICATION:
 * This test suite verifies the correctness and reliability of the StringPermutations
 * class implementation, ensuring all recursive and iterative algorithms function properly.
 *
 * Test Coverage:
 * - Base cases: empty string, single character
 * - Recursive algorithm correctness
 * - Iterative algorithm correctness
 * - Duplicate handling (include/exclude)
 * - Algorithm consistency (recursive vs iterative)
 * - Validation and error handling
 * - Edge cases (special characters, numbers)
 * - Performance characteristics
 *
 * @author Lab 7
 * @version 1.0
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class StringPermutationsTest {

    private StringPermutations permutations;

    @BeforeEach
    public void setUp() {
        permutations = new StringPermutations();
    }

    // ========================================
    // Base Case Tests
    // ========================================

    @Test
    @Order(1)
    @DisplayName("Test recursive permutations of empty string")
    public void testRecursiveEmptyString() {
        List<String> results = permutations.generatePermutationsRecursive("", false);

        assertEquals(1, results.size(), "Empty string should have one permutation");
        assertEquals("", results.get(0), "Permutation should be empty string");
    }

    @Test
    @Order(2)
    @DisplayName("Test iterative permutations of empty string")
    public void testIterativeEmptyString() {
        List<String> results = permutations.generatePermutationsIterative("", false);

        assertEquals(1, results.size(), "Empty string should have one permutation");
        assertEquals("", results.get(0), "Permutation should be empty string");
    }

    @Test
    @Order(3)
    @DisplayName("Test recursive permutations of single character")
    public void testRecursiveSingleCharacter() {
        List<String> results = permutations.generatePermutationsRecursive("A", false);

        assertEquals(1, results.size(), "Single character should have one permutation");
        assertEquals("A", results.get(0), "Permutation should be the character itself");
    }

    @Test
    @Order(4)
    @DisplayName("Test iterative permutations of single character")
    public void testIterativeSingleCharacter() {
        List<String> results = permutations.generatePermutationsIterative("A", false);

        assertEquals(1, results.size(), "Single character should have one permutation");
        assertEquals("A", results.get(0), "Permutation should be the character itself");
    }

    // ========================================
    // Recursive Algorithm Tests
    // ========================================

    @Test
    @Order(5)
    @DisplayName("Test recursive permutations of two characters")
    public void testRecursiveTwoCharacters() {
        List<String> results = permutations.generatePermutationsRecursive("AB", false);

        assertEquals(2, results.size(), "Two characters should have 2 permutations");
        assertTrue(results.contains("AB"), "Should contain AB");
        assertTrue(results.contains("BA"), "Should contain BA");
    }

    @Test
    @Order(6)
    @DisplayName("Test recursive permutations of three characters")
    public void testRecursiveThreeCharacters() {
        List<String> results = permutations.generatePermutationsRecursive("ABC", false);

        assertEquals(6, results.size(), "Three characters should have 6 permutations (3!)");

        String[] expected = {"ABC", "ACB", "BAC", "BCA", "CAB", "CBA"};
        for (String perm : expected) {
            assertTrue(results.contains(perm), "Should contain " + perm);
        }
    }

    @Test
    @Order(7)
    @DisplayName("Test recursive permutations of four characters")
    public void testRecursiveFourCharacters() {
        List<String> results = permutations.generatePermutationsRecursive("ABCD", false);

        assertEquals(24, results.size(), "Four characters should have 24 permutations (4!)");

        // Verify all permutations are valid
        for (String perm : results) {
            assertTrue(permutations.isValidPermutation("ABCD", perm),
                "All results should be valid permutations");
        }
    }

    @Test
    @Order(8)
    @DisplayName("Test recursive swap algorithm")
    public void testRecursiveSwapAlgorithm() {
        List<String> results = permutations.generatePermutationsRecursiveSwap("ABC", false);

        assertEquals(6, results.size(), "Should generate all 6 permutations");

        String[] expected = {"ABC", "ACB", "BAC", "BCA", "CAB", "CBA"};
        for (String perm : expected) {
            assertTrue(results.contains(perm), "Should contain " + perm);
        }
    }

    // ========================================
    // Iterative Algorithm Tests
    // ========================================

    @Test
    @Order(9)
    @DisplayName("Test iterative permutations of two characters")
    public void testIterativeTwoCharacters() {
        List<String> results = permutations.generatePermutationsIterative("AB", false);

        assertEquals(2, results.size(), "Two characters should have 2 permutations");
        assertTrue(results.contains("AB"), "Should contain AB");
        assertTrue(results.contains("BA"), "Should contain BA");
    }

    @Test
    @Order(10)
    @DisplayName("Test iterative permutations of three characters")
    public void testIterativeThreeCharacters() {
        List<String> results = permutations.generatePermutationsIterative("ABC", false);

        assertEquals(6, results.size(), "Three characters should have 6 permutations");

        String[] expected = {"ABC", "ACB", "BAC", "BCA", "CAB", "CBA"};
        for (String perm : expected) {
            assertTrue(results.contains(perm), "Should contain " + perm);
        }
    }

    @Test
    @Order(11)
    @DisplayName("Test iterative permutations of four characters")
    public void testIterativeFourCharacters() {
        List<String> results = permutations.generatePermutationsIterative("ABCD", false);

        assertEquals(24, results.size(), "Four characters should have 24 permutations");

        for (String perm : results) {
            assertTrue(permutations.isValidPermutation("ABCD", perm),
                "All results should be valid permutations");
        }
    }

    @Test
    @Order(12)
    @DisplayName("Test lexicographic algorithm")
    public void testLexicographicAlgorithm() {
        List<String> results = permutations.generatePermutationsLexicographic("ABC", false);

        assertEquals(6, results.size(), "Should generate all 6 permutations");

        // Verify lexicographic order
        assertEquals("ABC", results.get(0), "Should start with ABC");
        assertEquals("ACB", results.get(1), "Second should be ACB");
        assertEquals("CBA", results.get(5), "Last should be CBA");
    }

    // ========================================
    // Duplicate Handling Tests
    // ========================================

    @Test
    @Order(13)
    @DisplayName("Test recursive with duplicates - exclude duplicates")
    public void testRecursiveWithDuplicatesExcluded() {
        List<String> results = permutations.generatePermutationsRecursive("AAB", true);

        // AAB has 3!/2! = 3 unique permutations
        assertEquals(3, results.size(), "Should have 3 unique permutations");
        assertTrue(results.contains("AAB"), "Should contain AAB");
        assertTrue(results.contains("ABA"), "Should contain ABA");
        assertTrue(results.contains("BAA"), "Should contain BAA");
    }

    @Test
    @Order(14)
    @DisplayName("Test recursive with duplicates - include duplicates")
    public void testRecursiveWithDuplicatesIncluded() {
        List<String> results = permutations.generatePermutationsRecursive("AAB", false);

        // AAB generates 3! = 6 permutations (with duplicates)
        assertEquals(6, results.size(), "Should have 6 permutations including duplicates");
    }

    @Test
    @Order(15)
    @DisplayName("Test iterative with duplicates - exclude duplicates")
    public void testIterativeWithDuplicatesExcluded() {
        List<String> results = permutations.generatePermutationsIterative("AAB", true);

        assertEquals(3, results.size(), "Should have 3 unique permutations");
        assertTrue(results.contains("AAB"), "Should contain AAB");
        assertTrue(results.contains("ABA"), "Should contain ABA");
        assertTrue(results.contains("BAA"), "Should contain BAA");
    }

    @Test
    @Order(16)
    @DisplayName("Test with all duplicate characters")
    public void testAllDuplicateCharacters() {
        List<String> results = permutations.generatePermutationsRecursive("AAA", true);

        assertEquals(1, results.size(), "Should have only 1 unique permutation");
        assertEquals("AAA", results.get(0), "Should be AAA");
    }

    @Test
    @Order(17)
    @DisplayName("Test with multiple duplicate characters")
    public void testMultipleDuplicateCharacters() {
        List<String> results = permutations.generatePermutationsRecursive("AABB", true);

        // 4! / (2! * 2!) = 6 unique permutations
        assertEquals(6, results.size(), "Should have 6 unique permutations");

        Set<String> uniqueResults = new HashSet<>(results);
        assertEquals(results.size(), uniqueResults.size(), "All results should be unique");
    }

    // ========================================
    // Algorithm Consistency Tests
    // ========================================

    @Test
    @Order(18)
    @DisplayName("Test recursive and iterative produce same results")
    public void testRecursiveIterativeConsistency() {
        String input = "ABCD";

        List<String> recursiveResults = permutations.generatePermutationsRecursive(input, false);
        List<String> iterativeResults = permutations.generatePermutationsIterative(input, false);

        assertEquals(recursiveResults.size(), iterativeResults.size(),
            "Both algorithms should produce same number of results");

        Set<String> recursiveSet = new HashSet<>(recursiveResults);
        Set<String> iterativeSet = new HashSet<>(iterativeResults);

        assertEquals(recursiveSet, iterativeSet,
            "Both algorithms should produce the same permutations");
    }

    @Test
    @Order(19)
    @DisplayName("Test all algorithms produce same unique results")
    public void testAllAlgorithmsConsistency() {
        String input = "ABC";

        List<String> recursive = permutations.generatePermutationsRecursive(input, true);
        List<String> recursiveSwap = permutations.generatePermutationsRecursiveSwap(input, true);
        List<String> iterative = permutations.generatePermutationsIterative(input, true);
        List<String> lexicographic = permutations.generatePermutationsLexicographic(input, true);

        Set<String> set1 = new HashSet<>(recursive);
        Set<String> set2 = new HashSet<>(recursiveSwap);
        Set<String> set3 = new HashSet<>(iterative);
        Set<String> set4 = new HashSet<>(lexicographic);

        assertEquals(set1, set2, "Recursive and swap should match");
        assertEquals(set1, set3, "Recursive and iterative should match");
        assertEquals(set1, set4, "Recursive and lexicographic should match");
    }

    // ========================================
    // Validation Tests
    // ========================================

    @Test
    @Order(20)
    @DisplayName("Test null input throws exception - recursive")
    public void testNullInputRecursive() {
        assertThrows(IllegalArgumentException.class, () -> {
            permutations.generatePermutationsRecursive(null, false);
        }, "Should throw exception for null input");
    }

    @Test
    @Order(21)
    @DisplayName("Test null input throws exception - iterative")
    public void testNullInputIterative() {
        assertThrows(IllegalArgumentException.class, () -> {
            permutations.generatePermutationsIterative(null, false);
        }, "Should throw exception for null input");
    }

    @Test
    @Order(22)
    @DisplayName("Test isValidPermutation with valid permutations")
    public void testIsValidPermutationTrue() {
        assertTrue(permutations.isValidPermutation("ABC", "ACB"),
            "ACB is valid permutation of ABC");
        assertTrue(permutations.isValidPermutation("ABC", "CBA"),
            "CBA is valid permutation of ABC");
        assertTrue(permutations.isValidPermutation("HELLO", "OLLEH"),
            "OLLEH is valid permutation of HELLO");
    }

    @Test
    @Order(23)
    @DisplayName("Test isValidPermutation with invalid permutations")
    public void testIsValidPermutationFalse() {
        assertFalse(permutations.isValidPermutation("ABC", "ABD"),
            "ABD is not a permutation of ABC");
        assertFalse(permutations.isValidPermutation("ABC", "ABCD"),
            "ABCD is not a permutation of ABC (different length)");
        assertFalse(permutations.isValidPermutation("ABC", "AB"),
            "AB is not a permutation of ABC (different length)");
    }

    @Test
    @Order(24)
    @DisplayName("Test isValidPermutation with null inputs")
    public void testIsValidPermutationNull() {
        assertFalse(permutations.isValidPermutation(null, "ABC"),
            "Should return false for null original");
        assertFalse(permutations.isValidPermutation("ABC", null),
            "Should return false for null permutation");
        assertFalse(permutations.isValidPermutation(null, null),
            "Should return false for both null");
    }

    // ========================================
    // Expected Permutation Count Tests
    // ========================================

    @Test
    @Order(25)
    @DisplayName("Test expected permutations calculation - no duplicates")
    public void testExpectedPermutationsNoDuplicates() {
        assertEquals(1, permutations.calculateExpectedPermutations("A", true));
        assertEquals(2, permutations.calculateExpectedPermutations("AB", true));
        assertEquals(6, permutations.calculateExpectedPermutations("ABC", true));
        assertEquals(24, permutations.calculateExpectedPermutations("ABCD", true));
        assertEquals(120, permutations.calculateExpectedPermutations("ABCDE", true));
    }

    @Test
    @Order(26)
    @DisplayName("Test expected permutations calculation - with duplicates")
    public void testExpectedPermutationsWithDuplicates() {
        // AAB: 3!/2! = 3
        assertEquals(3, permutations.calculateExpectedPermutations("AAB", true));

        // AABB: 4!/(2!*2!) = 6
        assertEquals(6, permutations.calculateExpectedPermutations("AABB", true));

        // AAA: 3!/3! = 1
        assertEquals(1, permutations.calculateExpectedPermutations("AAA", true));

        // AAAB: 4!/3! = 4
        assertEquals(4, permutations.calculateExpectedPermutations("AAAB", true));
    }

    @Test
    @Order(27)
    @DisplayName("Test actual vs expected permutation count")
    public void testActualVsExpectedCount() {
        String[] testCases = {"A", "AB", "ABC", "AAB", "AABB", "ABCD"};

        for (String input : testCases) {
            List<String> results = permutations.generatePermutationsRecursive(input, true);
            long expected = permutations.calculateExpectedPermutations(input, true);

            assertEquals(expected, results.size(),
                "Actual count should match expected for: " + input);
        }
    }

    // ========================================
    // Edge Cases Tests
    // ========================================

    @Test
    @Order(28)
    @DisplayName("Test permutations with numbers")
    public void testPermutationsWithNumbers() {
        List<String> results = permutations.generatePermutationsRecursive("123", false);

        assertEquals(6, results.size(), "Should generate all permutations");
        assertTrue(results.contains("123"), "Should contain 123");
        assertTrue(results.contains("321"), "Should contain 321");
    }

    @Test
    @Order(29)
    @DisplayName("Test permutations with special characters")
    public void testPermutationsWithSpecialCharacters() {
        List<String> results = permutations.generatePermutationsRecursive("A@B", false);

        assertEquals(6, results.size(), "Should generate all permutations");
        assertTrue(results.contains("A@B"), "Should contain A@B");
        assertTrue(results.contains("@AB"), "Should contain @AB");
    }

    @Test
    @Order(30)
    @DisplayName("Test permutations with spaces")
    public void testPermutationsWithSpaces() {
        List<String> results = permutations.generatePermutationsRecursive("A B", false);

        assertEquals(6, results.size(), "Should generate all permutations");
        assertTrue(results.contains("A B"), "Should contain 'A B'");
        assertTrue(results.contains(" AB"), "Should contain ' AB'");
    }

    @Test
    @Order(31)
    @DisplayName("Test permutations of lowercase and uppercase")
    public void testPermutationsCaseSensitive() {
        List<String> results = permutations.generatePermutationsRecursive("AaBb", false);

        assertEquals(24, results.size(), "Should treat upper and lower case as different");

        // Verify all are valid permutations
        for (String perm : results) {
            assertTrue(permutations.isValidPermutation("AaBb", perm),
                "All results should be valid permutations");
        }
    }

    // ========================================
    // Performance Tests
    // ========================================

    @Test
    @Order(32)
    @DisplayName("Test performance comparison for small string")
    public void testPerformanceComparisonSmall() {
        String input = "ABCD";

        long recursiveStart = System.nanoTime();
        List<String> recursiveResults = permutations.generatePermutationsRecursive(input, false);
        long recursiveTime = System.nanoTime() - recursiveStart;

        long iterativeStart = System.nanoTime();
        List<String> iterativeResults = permutations.generatePermutationsIterative(input, false);
        long iterativeTime = System.nanoTime() - iterativeStart;

        assertEquals(recursiveResults.size(), iterativeResults.size(),
            "Both should produce same number of results");

        assertTrue(recursiveTime > 0 && iterativeTime > 0,
            "Both algorithms should take measurable time");
    }

    @Test
    @Order(33)
    @DisplayName("Test correctness with 5 characters")
    public void testCorrectnessFiveCharacters() {
        String input = "ABCDE";
        List<String> results = permutations.generatePermutationsRecursive(input, false);

        assertEquals(120, results.size(), "Should have 120 permutations (5!)");

        // Verify all are unique
        Set<String> uniqueResults = new HashSet<>(results);
        assertEquals(120, uniqueResults.size(), "All permutations should be unique");

        // Verify all are valid
        for (String perm : results) {
            assertTrue(permutations.isValidPermutation(input, perm),
                "Each result should be a valid permutation");
        }
    }

    // ========================================
    // Integration Tests
    // ========================================

    @Test
    @Order(34)
    @DisplayName("Integration test - complete workflow")
    public void testCompleteWorkflow() {
        String input = "ABC";

        // Test recursive with and without duplicates
        List<String> recursive = permutations.generatePermutationsRecursive(input, false);
        List<String> recursiveUnique = permutations.generatePermutationsRecursive(input, true);

        // Test iterative with and without duplicates
        List<String> iterative = permutations.generatePermutationsIterative(input, false);
        List<String> iterativeUnique = permutations.generatePermutationsIterative(input, true);

        // All should have 6 permutations (no duplicates in "ABC")
        assertEquals(6, recursive.size());
        assertEquals(6, recursiveUnique.size());
        assertEquals(6, iterative.size());
        assertEquals(6, iterativeUnique.size());

        // Calculate expected
        long expected = permutations.calculateExpectedPermutations(input, true);
        assertEquals(6, expected);

        // Verify all are valid
        for (String perm : recursive) {
            assertTrue(permutations.isValidPermutation(input, perm));
        }
    }

    @Test
    @Order(35)
    @DisplayName("Integration test with duplicates")
    public void testCompleteWorkflowWithDuplicates() {
        String input = "AAB";

        List<String> results = permutations.generatePermutationsRecursive(input, true);
        long expected = permutations.calculateExpectedPermutations(input, true);

        assertEquals(expected, results.size(), "Should match expected count");
        assertEquals(3, results.size(), "Should have 3 unique permutations");

        // Verify no duplicates
        Set<String> uniqueSet = new HashSet<>(results);
        assertEquals(results.size(), uniqueSet.size(), "All should be unique");

        // Verify all are valid
        for (String perm : results) {
            assertTrue(permutations.isValidPermutation(input, perm));
        }
    }
}
