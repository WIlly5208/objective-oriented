package mid;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.BiConsumer;

public class ToolPanel extends JPanel {
    private final ArrayList<JButton> buttons = new ArrayList<>();

    public ToolPanel(String[] tools, BiConsumer<String, JButton> onToolSelected) {
        setLayout(new GridLayout(tools.length, 1, 5, 5));

        for (String tool : tools) {
            JButton button = new JButton(tool);
            button.addActionListener(e -> onToolSelected.accept(tool, button));
            buttons.add(button);
            add(button);
        }
    }

    public void updateButtonState(JButton clickedButton) {
        for (JButton button : buttons) {
            button.setBackground(null);
            button.setForeground(Color.BLACK);
        }
        clickedButton.setBackground(Color.BLACK);
        clickedButton.setForeground(Color.WHITE);
    }
}
