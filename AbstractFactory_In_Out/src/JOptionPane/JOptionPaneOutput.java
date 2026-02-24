package JOptionPane;

import javax.swing.*;
import interfaces.*;

public class JOptionPaneOutput implements Output {

    @Override
    public void write(String message) {
        JOptionPane pane = new JOptionPane(message);
        JDialog dialog = pane.createDialog("Title");
        dialog.setVisible(true);
    }
}