package Console;

import interfaces.*;

public class ConsoleIOFactory implements IOFactory {

    @Override
    public Input createInput() {
        return new ConsoleInput();
    }

    @Override
    public Output createOutput() {
        return new ConsoleOutput();
    }
}