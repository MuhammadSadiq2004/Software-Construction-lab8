package recursion;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple JUnit 5 test for RecursiveFileSearch
 */
public class RecursiveFileSearchTest {

    @TempDir
    File tempDir;

    private RecursiveFileSearch fileSearch;

    @BeforeEach
    public void setUp() {
        fileSearch = new RecursiveFileSearch();
    }

    @Test
    public void testDefaultConstructor() {
        RecursiveFileSearch searcher = new RecursiveFileSearch();
        assertTrue(searcher.isCaseSensitive());
    }

    @Test
    public void testSearchSingleFile() throws IOException {
        File testFile = new File(tempDir, "test.txt");
        testFile.createNewFile();

        List<String> results = fileSearch.search(tempDir.getAbsolutePath(), "test.txt");
        assertEquals(1, results.size());
        assertTrue(results.get(0).endsWith("test.txt"));
    }

    @Test
    public void testSearchNonExistentFile() {
        List<String> results = fileSearch.search(tempDir.getAbsolutePath(), "nonexistent.txt");
        assertTrue(results.isEmpty());
    }

    @Test
    public void testSearchInSubdirectory() throws IOException {
        File subDir = new File(tempDir, "subdir");
        subDir.mkdir();
        File file1 = new File(tempDir, "file1.txt");
        File file2 = new File(subDir, "file1.txt");
        file1.createNewFile();
        file2.createNewFile();

        List<String> results = fileSearch.search(tempDir.getAbsolutePath(), "file1.txt");
        assertEquals(2, results.size());
    }

    @Test
    public void testCaseSensitiveSearch() throws IOException {
        File file = new File(tempDir, "TestFile.txt");
        file.createNewFile();

        RecursiveFileSearch caseSensitive = new RecursiveFileSearch(true);
        List<String> results1 = caseSensitive.search(tempDir.getAbsolutePath(), "TestFile.txt");
        List<String> results2 = caseSensitive.search(tempDir.getAbsolutePath(), "testfile.txt");

        assertEquals(1, results1.size());
        assertTrue(results2.isEmpty());
    }

    @Test
    public void testCaseInsensitiveSearch() throws IOException {
        File file = new File(tempDir, "TestFile.txt");
        file.createNewFile();

        RecursiveFileSearch caseInsensitive = new RecursiveFileSearch(false);
        List<String> results = caseInsensitive.search(tempDir.getAbsolutePath(), "testfile.txt");

        assertEquals(1, results.size());
    }

    @Test
    public void testMultipleFileSearch() throws IOException {
        File file1 = new File(tempDir, "file1.txt");
        File file2 = new File(tempDir, "file2.txt");
        file1.createNewFile();
        file2.createNewFile();

        Map<String, List<String>> results = fileSearch.searchMultiple(
            tempDir.getAbsolutePath(), "file1.txt", "file2.txt"
        );

        assertEquals(2, results.size());
        assertEquals(1, results.get("file1.txt").size());
        assertEquals(1, results.get("file2.txt").size());
    }

    @Test
    public void testFileOccurrenceCount() throws IOException {
        File subDir = new File(tempDir, "subdir");
        subDir.mkdir();
        File file1 = new File(tempDir, "dup.txt");
        File file2 = new File(subDir, "dup.txt");
        file1.createNewFile();
        file2.createNewFile();

        fileSearch.search(tempDir.getAbsolutePath(), "dup.txt");
        assertEquals(2, fileSearch.getFileCount("dup.txt"));
    }

    @Test
    public void testNullDirectoryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            fileSearch.search(null, "test.txt");
        });
    }

    @Test
    public void testNullFileNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            fileSearch.search(tempDir.getAbsolutePath(), null);
        });
    }

    @Test
    public void testNonExistentDirectoryThrowsException() {
        assertThrows(RuntimeException.class, () -> {
            fileSearch.search(tempDir.getAbsolutePath() + "/nonexistent", "test.txt");
        });
    }
}
