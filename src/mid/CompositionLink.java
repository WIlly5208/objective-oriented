package mid;
import java.awt.*;

class CompositionLink extends ConnectionLink {
    public CompositionLink(ConnectionPort start, ConnectionPort end) {
        super(start, end);
    }

    @Override
    protected void drawArrow(Graphics g, int xStart, int yStart, int xEnd, int yEnd) {
        ArrowDrawer.drawDiamond(g, xEnd, yEnd); // 固定畫在尾端
    }
}
