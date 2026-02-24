package JOptionPane;

import javax.swing.JOptionPane;
import interfaces.*;

public class JOptionPaneInput implements Input {

    @Override
    public String read() {
        return JOptionPane.showInputDialog("Enter value:");
    }
}