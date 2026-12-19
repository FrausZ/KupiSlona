package oop;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class SlonCliTest {
    private String runWith(String input) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        new SlonCli(new Slon(),
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)), out).run();
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void printsGreetingAndAnswersEachLine() {
        String output = runWith("не хочу\nне буду\n");
        assertTrue(output.contains("Привет!"));
        assertTrue(output.contains("Все говорят \"не хочу\"."));
        assertTrue(output.contains("Все говорят \"не буду\"."));
    }

    @Test
    void finishesOnEndOfInput() {
        assertDoesNotThrow(() -> runWith(""));
    }
}
