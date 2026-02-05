package Assignment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test cases for the Competitor class
 */
class CompetitorTest {

    private Competitor competitor;
    private Name testName;
    private int[] testScores;

    @BeforeEach
    void setUp() {
        testName = new Name("John", "Doe");
        testScores = new int[]{4, 5, 3, 4, 5};
        competitor = new Competitor(101, testName, "Intermediate", "USA", testScores);
    }

    @Test
    @DisplayName("Test 1: Constructor initializes all fields correctly")
    void testConstructorInitialization() {
        assertEquals(101, competitor.getCompetitorID());
        assertEquals(testName, competitor.getName());
        assertEquals("Intermediate", competitor.getLevel());
        assertEquals("USA", competitor.getCountry());
        assertArrayEquals(testScores, competitor.getScoreArray());
    }

    @Test
    @DisplayName("Test 2: Constructor handles scores array shorter than 5")
    void testConstructorWithShorterScoresArray() {
        int[] shortScores = new int[]{3, 4};
        Competitor shortCompetitor = new Competitor(102, testName, "Beginner", "UK", shortScores);
        
        int[] expectedScores = new int[]{3, 4, 0, 0, 0};
        assertArrayEquals(expectedScores, shortCompetitor.getScoreArray());
    }

    @Test
    @DisplayName("Test 3: Constructor handles scores array longer than 5")
    void testConstructorWithLongerScoresArray() {
        int[] longScores = new int[]{5, 4, 3, 2, 1, 5, 4};
        Competitor longCompetitor = new Competitor(103, testName, "Advanced", "Canada", longScores);
        
        int[] expectedScores = new int[]{5, 4, 3, 2, 1};
        assertArrayEquals(expectedScores, longCompetitor.getScoreArray());
    }

    @Test
    @DisplayName("Test 4: setScoreForRound updates score correctly for valid index")
    void testSetScoreForRoundValid() {
        competitor.setScoreForRound(2, 5);
        assertEquals(5, competitor.getScoreArray()[2]);
    }

    @Test
    @DisplayName("Test 5: setScoreForRound ignores invalid negative index")
    void testSetScoreForRoundInvalidNegative() {
        int[] originalScores = competitor.getScoreArray().clone();
        competitor.setScoreForRound(-1, 5);
        assertArrayEquals(originalScores, competitor.getScoreArray());
    }

    @Test
    @DisplayName("Test 6: setScoreForRound ignores invalid index >= 5")
    void testSetScoreForRoundInvalidTooLarge() {
        int[] originalScores = competitor.getScoreArray().clone();
        competitor.setScoreForRound(5, 5);
        assertArrayEquals(originalScores, competitor.getScoreArray());
    }

    @Test
    @DisplayName("Test 7: getTotalScore calculates sum correctly")
    void testGetTotalScore() {
        // testScores = {4, 5, 3, 4, 5}, sum = 21
        assertEquals(21, competitor.getTotalScore());
    }

    @Test
    @DisplayName("Test 8: getOverallScore calculates average correctly")
    void testGetOverallScore() {
        // testScores = {4, 5, 3, 4, 5}, average = 21/5 = 4.2
        assertEquals(4.2, competitor.getOverallScore(), 0.001);
    }

    @Test
    @DisplayName("Test 9: getOverallScore with zero scores")
    void testGetOverallScoreWithZeroScores() {
        int[] zeroScores = new int[]{0, 0, 0, 0, 0};
        Competitor zeroCompetitor = new Competitor(104, testName, "Beginner", "Nepal", zeroScores);
        assertEquals(0.0, zeroCompetitor.getOverallScore(), 0.001);
    }

    @Test
    @DisplayName("Test 10: getFullDetails returns complete information")
    void testGetFullDetails() {
        String details = competitor.getFullDetails();
        
        assertTrue(details.contains("Competitor ID: 101"));
        assertTrue(details.contains("Level: Intermediate"));
        assertTrue(details.contains("Country: USA"));
        assertTrue(details.contains("Scores: 4 5 3 4 5"));
        assertTrue(details.contains("Overall Score: 4.2"));
    }
}