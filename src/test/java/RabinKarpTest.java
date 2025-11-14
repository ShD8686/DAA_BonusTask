import org.example.RabinKarp;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RabinKarpTest {

    @Test
    void testShortString() {
        String text = "hello world";
        String pattern = "world";
        List<Integer> matches = RabinKarp.search(text, pattern);

        assertEquals(1, matches.size());
        assertEquals(6, matches.get(0));
    }

    @Test
    void testMediumStringWithMultipleMatches() {
        String text = "ababcabcabababc";
        String pattern = "abc";
        List<Integer> matches = RabinKarp.search(text, pattern);

        assertEquals(3, matches.size());
        assertEquals(List.of(2, 5, 12), matches);
    }

    @Test
    void testLongString() {
        String text = "a" + "b".repeat(98) + "a";
        String pattern = "ba";
        List<Integer> matches = RabinKarp.search(text, pattern);

        assertEquals(1, matches.size());
        assertEquals(98, matches.get(0));
    }

    @Test
    void testNoMatches() {
        String text = "abcdefgh";
        String pattern = "xyz";
        List<Integer> matches = RabinKarp.search(text, pattern);

        assertTrue(matches.isEmpty());
    }

    @Test
    void testEmptyPattern() {
        String text = "test";
        String pattern = "";
        List<Integer> matches = RabinKarp.search(text, pattern);

        assertTrue(matches.isEmpty());
    }

    @Test
    void testPatternLongerThanText() {
        String text = "abc";
        String pattern = "abcd";
        List<Integer> matches = RabinKarp.search(text, pattern);

        assertTrue(matches.isEmpty());
    }

    @Test
    void testExactMatch() {
        String text = "abc";
        String pattern = "abc";
        List<Integer> matches = RabinKarp.search(text, pattern);

        assertEquals(1, matches.size());
        assertEquals(0, matches.get(0));
    }
}