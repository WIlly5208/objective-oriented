package mid;

import javax.swing.*;

public class EditMenuBar extends JMenuBar {

    public EditMenuBar(CanvasPanel canvas) {
        JMenu editMenu = new JMenu("Edit");

        JMenuItem groupItem = new JMenuItem("Group");
        groupItem.addActionListener(e -> canvas.groupSelected());

        JMenuItem ungroupItem = new JMenuItem("Ungroup");
        ungroupItem.addActionListener(e -> canvas.ungroupSelected());

        JMenuItem labelItem = new JMenuItem("Label");
        labelItem.addActionListener(e -> canvas.customizeLabel());

        editMenu.add(groupItem);
        editMenu.add(ungroupItem);
        editMenu.add(labelItem);
        add(editMenu);
    }
}
