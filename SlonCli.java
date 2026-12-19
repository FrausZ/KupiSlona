package oop;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/** Консольный интерфейс к боту. Единственный класс, работающий с консолью. */
public class SlonCli {
    private final Slon slon;
    private final InputStream in;
    private final PrintStream out;

    public SlonCli(Slon slon, InputStream in, PrintStream out) {
        this.slon = slon;
        this.in = in;
        this.out = out;
    }

    public void run() {
        Scanner scanner = new Scanner(in);
        out.println(slon.start());
        while (scanner.hasNextLine()) {
            out.println();
            out.println(slon.reply(scanner.nextLine()));
        }
    }

    public static void main(String[] args) {
        new SlonCli(new Slon(), System.in, System.out).run();
    }
}
