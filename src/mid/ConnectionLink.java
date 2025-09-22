package mid;

import java.awt.*;

abstract class ConnectionLink {
    protected ConnectionPort startPort, endPort;

    public ConnectionLink(ConnectionPort start, ConnectionPort end) {
        this.startPort = start;
        this.endPort = end;
    }

    public void draw(Graphics g) {
        double angle = Math.atan2(endPort.y - startPort.y, endPort.x - startPort.x);
        int gap = 10;

        int newStartX = (int)(startPort.x + gap * Math.cos(angle));
        int newStartY = (int)(startPort.y + gap * Math.sin(angle));
        int newEndX = (int)(endPort.x - gap * Math.cos(angle));
        int newEndY = (int)(endPort.y - gap * Math.sin(angle));

        g.setColor(Color.BLACK);
        g.drawLine(newStartX, newStartY, newEndX, newEndY);

        // 延伸點：讓子類去畫箭頭
        drawArrow(g, startPort.x, startPort.y, endPort.x, endPort.y);
    }

    protected abstract void drawArrow(Graphics g, int xStart, int yStart, int xEnd, int yEnd);
}
