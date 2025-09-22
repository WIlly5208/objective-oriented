package mid;
import java.awt.*;
class ArrowDrawer {
    public static void drawSolidArrow(Graphics g, int xStart, int yStart, int xEnd, int yEnd) {
        drawArrow(g, xStart, yStart, xEnd, yEnd, true);
    }

    public static void drawHollowArrow(Graphics g, int xStart, int yStart, int xEnd, int yEnd) {
        drawArrow(g, xStart, yStart, xEnd, yEnd, false);
    }

    private static void drawArrow(Graphics g, int xStart, int yStart, int xEnd, int yEnd, boolean filled) {
        int arrowLength = 12, arrowWidth = 6, gap = 8;
        double angle = Math.atan2(yEnd - yStart, xEnd - xStart);
        int tipX = (int) (xEnd - gap * Math.cos(angle));
        int tipY = (int) (yEnd - gap * Math.sin(angle));
        int baseX = (int) (tipX - arrowLength * Math.cos(angle));
        int baseY = (int) (tipY - arrowLength * Math.sin(angle));
        int leftX = (int) (baseX + arrowWidth * Math.sin(angle));
        int leftY = (int) (baseY - arrowWidth * Math.cos(angle));
        int rightX = (int) (baseX - arrowWidth * Math.sin(angle));
        int rightY = (int) (baseY + arrowWidth * Math.cos(angle));
        Polygon arrow = new Polygon(new int[]{tipX, leftX, rightX}, new int[]{tipY, leftY, rightY}, 3);
        if (filled) {
            g.fillPolygon(arrow);
        } else {
            g.setColor(Color.WHITE);
            g.fillPolygon(arrow);
            g.setColor(Color.BLACK);
            g.drawPolygon(arrow);
        }
    }

    public static void drawDiamond(Graphics g, int x, int y) {
        int size = 8;
        Polygon diamond = new Polygon(
            new int[]{x, x - size, x, x + size},
            new int[]{y - size, y, y + size, y},
            4
        );
        g.setColor(Color.BLACK);
        g.fillPolygon(diamond);
    }
}
