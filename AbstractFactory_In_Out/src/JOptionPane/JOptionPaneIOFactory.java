package JOptionPane;

import interfaces.*;

public class JOptionPaneIOFactory implements IOFactory {

    @Override
    public Input createInput() {
        return new JOptionPaneInput();
    }

    @Override
    public Output createOutput() {
        return new JOptionPaneOutput();
    }
}