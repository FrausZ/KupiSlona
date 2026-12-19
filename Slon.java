package oop;

public class Slon {
    public static final String HELP_COMMAND = "\\help";
    public static final String FIRST_QUESTION = "Купи слона!";

    private static final String HELP_TEXT =
            "Я - продавец слона.\n"
            + "Что бы ты ни ответил, я скажу: \"Все говорят ...\", а ты купи слона!\n"
            + "Для справки используй " + HELP_COMMAND;

    /** Реплики бота при старте диалога. */
    public String start() {
        return "Привет!\n" + HELP_TEXT + "\n" + FIRST_QUESTION;
    }

    /** Реакция бота на очередную реплику пользователя. */
    public String reply(String userMessage) {
        String message = userMessage == null ? "" : userMessage.strip();
        if (message.equals(HELP_COMMAND)) {
            return HELP_TEXT;
        }
        return "Все говорят \"" + message + "\".\nА ты купи слона!";
    }
}
