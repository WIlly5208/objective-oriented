package mid;
import java.awt.*;

class GeneralizationLink extends ConnectionLink {
    public GeneralizationLink(ConnectionPort start, ConnectionPort end) {
        super(start, end);
    }

    @Override
    protected void drawArrow(Graphics g, int xStart, int yStart, int xEnd, int yEnd) {
        ArrowDrawer.drawHollowArrow(g, xStart, yStart, xEnd, yEnd);
    }
}
