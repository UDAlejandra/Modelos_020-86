import interfaces.*;
import Console.ConsoleIOFactory;
import JOptionPane.JOptionPaneIOFactory;

public class Application {

    private final Input input;
    private final Output output;

    public Application(IOFactory factory) {
        this.input = factory.createInput();
        this.output = factory.createOutput();
    }

    public void run() {
        output.write("What is your name?");
        String name = input.read();
        output.write("Hello, " + name + "!");
        System.exit(0);
    }

    public static void main(String[] args) {

    // Temporary console I/O to ask the user
    IOFactory tempFactory = new ConsoleIOFactory();
    Input tempInput = tempFactory.createInput();
    Output tempOutput = tempFactory.createOutput();

    tempOutput.write("Select interface type: (1) Console  (2) GUI");
    String choice = tempInput.read();

    IOFactory factory;

    if (choice.equals("2")) {
        factory = new JOptionPaneIOFactory();
    } else {
        factory = new ConsoleIOFactory();
    }

    Application app = new Application(factory);
    app.run();
}}