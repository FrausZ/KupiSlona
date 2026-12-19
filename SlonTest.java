package oop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SlonTest {
    private final Slon slon = new Slon();

    @Test
    void startMentionsHelpAndAsksToBuyElephant() {
        String start = slon.start();
        assertTrue(start.contains(Slon.HELP_COMMAND));
        assertTrue(start.endsWith(Slon.FIRST_QUESTION));
    }

    @Test
    void repeatsUserMessageInQuotes() {
        assertEquals("Все говорят \"не хочу\".\nА ты купи слона!", slon.reply("не хочу"));
    }

    @Test
    void handlesEmptyMessage() {
        assertEquals("Все говорят \"\".\nА ты купи слона!", slon.reply(""));
    }

    @Test
    void handlesNullMessage() {
        assertEquals("Все говорят \"\".\nА ты купи слона!", slon.reply(null));
    }

    @Test
    void stripsSurroundingWhitespace() {
        assertEquals("Все говорят \"ок\".\nА ты купи слона!", slon.reply("  ок \n"));
    }

    @Test
    void helpCommandReturnsHelpInsteadOfTeasing() {
        String answer = slon.reply("\\help");
        assertTrue(answer.contains("продавец слона"));
        assertFalse(answer.startsWith("Все говорят"));
    }

    @Test
    void helpIsRecognisedWithSpaces() {
        assertEquals(slon.reply("\\help"), slon.reply(" \\help "));
    }

    @Test
    void dialogsDoNotAffectEachOther() {
        slon.reply("первый");
        assertEquals("Все говорят \"второй\".\nА ты купи слона!", slon.reply("второй"));
    }
}
