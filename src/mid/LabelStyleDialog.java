// LabelStyleDialog.java
package mid;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LabelStyleDialog extends JDialog {
    private JTextField nameField;
    private JComboBox<String> shapeCombo;
    private JButton colorButton;
    private JSpinner fontSizeSpinner;
    private Color chosenColor;
    private boolean okPressed = false;
    
    public LabelStyleDialog(Frame parent, Shape shape) {
        super(parent, "Custom Label Style", true);
        setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        
        panel.add(new JLabel("Label Name:"));
        nameField = new JTextField(shape.labelName);
        panel.add(nameField);
        
        panel.add(new JLabel("Label Shape:"));
        shapeCombo = new JComboBox<>(new String[] {"Rectangle", "Oval"});
        shapeCombo.setSelectedItem(shape.labelShape);
        panel.add(shapeCombo);
        
        panel.add(new JLabel("Font Size:"));
        fontSizeSpinner = new JSpinner(new SpinnerNumberModel(shape.labelFontSize, 8, 72, 1));
        panel.add(fontSizeSpinner);
        
        panel.add(new JLabel("Label Color:"));
        chosenColor = shape.labelBackground;
        colorButton = new JButton();
        colorButton.setBackground(chosenColor);
        colorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Color newColor = JColorChooser.showDialog(LabelStyleDialog.this, "Choose Label Color", chosenColor);
                if (newColor != null) {
                    chosenColor = newColor;
                    colorButton.setBackground(chosenColor);
                }
            }
        });
        panel.add(colorButton);
        
        add(panel, BorderLayout.CENTER);
        
        JPanel btnPanel = new JPanel();
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Cancel");
        okButton.addActionListener(e -> { okPressed = true; setVisible(false); });
        cancelButton.addActionListener(e -> { okPressed = false; setVisible(false); });
        btnPanel.add(okButton);
        btnPanel.add(cancelButton);
        add(btnPanel, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(parent);
    }
    
    public boolean isOkPressed() {
        return okPressed;
    }
    
    public String getLabelName() {
        return nameField.getText();
    }
    
    public String getLabelShape() {
        return (String) shapeCombo.getSelectedItem();
    }
    
    public int getFontSize() {
        return (Integer) fontSizeSpinner.getValue();
    }
    
    public Color getLabelColor() {
        return chosenColor;
    }
}

