package Console;

import interfaces.*;

public class ConsoleOutput implements Output {

    @Override
    public void write(String message) {
        System.out.println(message);
    }
}
