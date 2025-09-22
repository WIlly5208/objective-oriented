package mid;

import java.awt.*;
import java.util.ArrayList;

class CompositeShape extends Shape {
    private ArrayList<Shape> components = new ArrayList<>();

    public CompositeShape(int depth) {
        super(0, 0, 0, 0, depth);
    }

    public void addShape(Shape shape) {
        components.add(shape);
        recalculateBounds();
    }
    
    // 取得內部組件（用於 ungroup）
    public ArrayList<Shape> getComponents() {
        return new ArrayList<>(components);
    }

    private void recalculateBounds() {
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        for (Shape shape : components) {
            minX = Math.min(minX, shape.x);
            minY = Math.min(minY, shape.y);
            maxX = Math.max(maxX, shape.x + shape.width);
            maxY = Math.max(maxY, shape.y + shape.height);
        }
        this.x = minX;
        this.y = minY;
        this.width = maxX - minX;
        this.height = maxY - minY;
    }

     // 將群組中的所有子物件移動指定的偏移量
     public void moveBy(int dx, int dy) {
        for (Shape child : components) {
            child.x += dx;
            child.y += dy;
            if (!(child instanceof CompositeShape)) {
                child.updatePorts();
            }
            else {
                ((CompositeShape)child).moveBy(dx, dy);
            }
        }
        recalculateBounds();
    }

    public void updatePorts(){};

    @Override
    public void draw(Graphics g) {
        // 先繪製內部所有物件
        
        for (Shape shape : components) {
            shape.draw(g);
        }
        
        
        // 如果 Composite 被選取，強制要求所有內部的基本物件繪製出連接埠
        if (isSelected) {
            // 畫出群組區域（綠色框）
            g.setColor(Color.GREEN);
            g.drawRect(x, y, width, height);
            for (Shape shape : components) {
                // 若為 Composite，遞迴呼叫 drawPorts
                if (shape instanceof CompositeShape) {
                    ((CompositeShape) shape).drawPorts(g);
                } else {
                    shape.drawPorts(g);
                }
            }
        }
    }
    
    // 提供一個遞迴繪製內部連接埠的方法
    public void drawPorts(Graphics g) {
         for (Shape shape : components) {
             if (shape instanceof CompositeShape) {
                 ((CompositeShape) shape).drawPorts(g);
             } else {
                 shape.drawPorts(g);
             }
         }
    }
}