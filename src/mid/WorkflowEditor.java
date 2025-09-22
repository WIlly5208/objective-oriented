package mid;

import javax.swing.*;
import java.awt.*;

public class WorkflowEditor extends JFrame {
    private CanvasPanel canvas;
    private ToolPanel toolPanel;

    public WorkflowEditor() {
        setTitle("Workflow Design Editor");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        canvas = new CanvasPanel();

        // 建立工具面板並傳入事件處理邏輯
        String[] tools = {"Select", "Association", "Generalization", "Composition", "Rect", "Oval"};
        toolPanel = new ToolPanel(tools, this::onToolSelected);
        add(toolPanel, BorderLayout.WEST);

        add(canvas, BorderLayout.CENTER);

        setJMenuBar(new EditMenuBar(canvas));
    }

    private void onToolSelected(String tool, JButton clickedButton) {
        canvas.setTool(tool);
        toolPanel.updateButtonState(clickedButton);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WorkflowEditor().setVisible(true));
    }
}
