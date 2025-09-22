package mid;
import java.awt.*;


// 橢圓：更新連接埠座標
class OvalShape extends Shape {
    public OvalShape(int x, int y, int width, int height, int depth) {
        super(x, y, width, height, depth);
        initializePorts();
    }

    protected void initializePorts() {
        ports.add(new ConnectionPort(x + width / 2, y));           // 上方
        ports.add(new ConnectionPort(x + width / 2, y + height));    // 下方
        ports.add(new ConnectionPort(x, y + height / 2));            // 左方
        ports.add(new ConnectionPort(x + width, y + height / 2));    // 右方
    }
    
    public void updatePorts() {
        if (ports.size() >= 4) {
            ports.get(0).x = x + width / 2;    ports.get(0).y = y;
            ports.get(1).x = x + width / 2;    ports.get(1).y = y + height;
            ports.get(2).x = x;                ports.get(2).y = y + height / 2;
            ports.get(3).x = x + width;          ports.get(3).y = y + height / 2;
        }
    }
    
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, width, height);
        if (isSelected) {
            drawPorts(g);
            drawLabel(g);
        }
    }
}
