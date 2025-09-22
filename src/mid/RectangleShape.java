package mid;
import java.awt.*;

// 矩形：更新連接埠座標（避免產生新的 ConnectionPort 物件，以免失去連結）
class RectangleShape extends Shape {
    public RectangleShape(int x, int y, int width, int height, int depth) {
        super(x, y, width, height, depth);
        initializePorts();
    }

    protected void initializePorts() {
        ports.add(new ConnectionPort(x, y));                        // 左上
        ports.add(new ConnectionPort(x + width, y));                // 右上
        ports.add(new ConnectionPort(x, y + height));               // 左下
        ports.add(new ConnectionPort(x + width, y + height));       // 右下
        ports.add(new ConnectionPort(x + width / 2, y));            // 上中
        ports.add(new ConnectionPort(x + width / 2, y + height));   // 下中
        ports.add(new ConnectionPort(x, y + height / 2));           // 左中
        ports.add(new ConnectionPort(x + width, y + height / 2));   // 右中
    }
    
    // 更新 port 的位置，讓連結能自動調整
    public void updatePorts() {
        if (ports.size() >= 8) {
            ports.get(0).x = x;               ports.get(0).y = y;
            ports.get(1).x = x + width;         ports.get(1).y = y;
            ports.get(2).x = x;               ports.get(2).y = y + height;
            ports.get(3).x = x + width;         ports.get(3).y = y + height;
            ports.get(4).x = x + width/2;       ports.get(4).y = y;
            ports.get(5).x = x + width/2;       ports.get(5).y = y + height;
            ports.get(6).x = x;               ports.get(6).y = y + height/2;
            ports.get(7).x = x + width;         ports.get(7).y = y + height/2;
        }
    }
    
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, width, height);
        if (isSelected) {
            drawPorts(g);
            drawLabel(g);
        }
    }
}
