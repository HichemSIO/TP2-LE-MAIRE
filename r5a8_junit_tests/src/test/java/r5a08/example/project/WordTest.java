package r5a08.example.project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WordTest {

    @Test
    void should_check_one_correct_letter() {
        // Arrange
        Word word = new Word("E");
        Letter expected = Letter.CORRECT; // Expected value

        // Act
        Score score = word.guess("E");
        Letter actual = score.letter(0); // Actual value

        // Assert
        assertEquals(expected, actual);

        System.out.println("Le mot est correcte");
    }

    @Test
    void should_check_one_incorrect_letter() {
        // Arrange
        Word word = new Word("E");
        Letter expected = Letter.INCORRECT; // Expected value

        // Act
        Score score = word.guess("A");
        Letter actual = score.letter(0); // Actual value

        // Assert
        assertEquals(expected, actual);

        System.out.println("le mot est  INCORRECT");
    }
}
