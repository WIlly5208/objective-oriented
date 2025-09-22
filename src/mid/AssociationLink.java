package mid;
import java.awt.*;

class AssociationLink extends ConnectionLink {
    public AssociationLink(ConnectionPort start, ConnectionPort end) {
        super(start, end);
    }

    @Override
    protected void drawArrow(Graphics g, int xStart, int yStart, int xEnd, int yEnd) {
        ArrowDrawer.drawSolidArrow(g, xStart, yStart, xEnd, yEnd);
    }
}
