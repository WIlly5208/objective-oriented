package mid;
import java.awt.*;
import java.util.ArrayList;


abstract class Shape {
    protected int x, y, width, height, depth;
    protected boolean isSelected = false;
    protected ArrayList<ConnectionPort> ports = new ArrayList<>();

    // 新增標籤屬性（預設值可依需求調整）
    protected String labelName = "Class";  
    protected String labelShape = "Rectangle";  // 或 "Oval"
    protected Color labelBackground = Color.WHITE;
    protected int labelFontSize = 12;

    public Shape(int x, int y, int width, int height, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    public abstract void draw(Graphics g);

    public abstract void updatePorts();

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public boolean getSelected() {
        return isSelected;
    }

    public boolean containsPoint(int px, int py) {
        return px >= x && px <= x + width && py >= y && py <= y + height;
    }

    public ConnectionPort getClosestPort(int px, int py) {
        for (ConnectionPort port : ports) {
            if (Math.abs(port.x - px) < 10 && Math.abs(port.y - py) < 10) {
                return port;
            }
        }
        return null;
    }

    // 新增方法：畫出連接埠（可被強制呼叫，例如在群組被選取時）
    public void drawPorts(Graphics g) {
        g.setColor(Color.BLACK);
        for (ConnectionPort port : ports) {
            g.fillRect(port.x - 10, port.y - 10, 20, 20);
        }
    }
    public void drawLabel(Graphics g) {
        if (labelName == null || labelName.isEmpty()) {
            return;
        }
        
        Font font = new Font("SansSerif", Font.PLAIN, labelFontSize);
        g.setFont(font);
        FontMetrics fm = g.getFontMetrics(font);
        int textWidth = fm.stringWidth(labelName);
        int textHeight = fm.getHeight();
        int padding = 15;
        
        // 計算 label 區域的寬度與高度
        int rectWidth = textWidth + 2 * padding;
        int rectHeight = textHeight * 2;
        
        // 設定 label 區域位於物件上方中央
        int rectX = x + (width - rectWidth) / 2;
        int rectY = y - rectHeight + 60; 
        
        // 計算基線 (baseline) 使文字垂直置中在該矩形內：
        // baseline = rectY + (rectHeight - (ascent + descent)) / 2 + ascent
        int baselineY = rectY + (rectHeight - fm.getAscent() - fm.getDescent()) / 2 + fm.getAscent();
        
        // 根據所選的 label 形狀決定繪製方式
        g.setColor(labelBackground);
        if (labelShape.equalsIgnoreCase("Rectangle")) {
            g.fillRect(rectX, rectY, rectWidth, rectHeight);
            g.setColor(Color.BLACK);
            g.drawRect(rectX, rectY, rectWidth, rectHeight);
        } else if (labelShape.equalsIgnoreCase("Oval")) {
            g.fillOval(rectX, rectY, rectWidth, rectHeight);
            g.setColor(Color.BLACK);
            g.drawOval(rectX, rectY, rectWidth, rectHeight);
        }
        
        // 水平置中
        int textX = rectX + (rectWidth - textWidth) / 2;
        g.setColor(Color.BLACK);
        g.drawString(labelName, textX, baselineY);
    }
    
}