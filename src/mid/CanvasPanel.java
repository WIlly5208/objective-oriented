package mid;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Comparator;



class CanvasPanel extends JPanel {
    private String currentTool = "Select";
    private final ArrayList<Shape> shapes = new ArrayList<>();
    private final ArrayList<ConnectionLink> connections = new ArrayList<>();
    
    // select 模式下使用
    private Point selectionStart = null; // 記錄拖曳起始點
    private Rectangle selectionBox = null; // 記錄選取區域
    
    // link 模式下使用
    private ConnectionPort startPort = null; // 連結的起點 connection port
    private Point dragPoint = null;          // 記錄拖曳過程中的目前位置 (用來預覽連結線)

     // 移動物件相關
     private Shape movingShape = null;
     private int dragOffsetX, dragOffsetY;

    public CanvasPanel() {
        setBackground(Color.WHITE);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // 點選事件：若在 Select 模式下，進行單一物件選取
                if ("Select".equals(currentTool)) {
                    if (movingShape == null) {
                        selectSingleObject(e.getX(), e.getY());
                    }
                }
                // 在建立物件模式下，直接點選建立基本物件
                else if ("Rect".equals(currentTool)) {
                    shapes.add(new RectangleShape(e.getX(), e.getY(), 120, 120, getNewDepth()));
                    repaint();
                } else if ("Oval".equals(currentTool)) {
                    shapes.add(new OvalShape(e.getX(), e.getY(), 120, 80, getNewDepth()));
                    repaint();
                }
                // 連結模式不以 mouseClicked 建立連結
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // 在 Select 模式下，開始進行區域選取
                if ("Select".equals(currentTool)) {

                    // 檢查是否點擊在已選取物件上（先以 depth 較高者為主）
                    movingShape = null;
                    for (int i = shapes.size() - 1; i >= 0; i--) {
                        Shape shape = shapes.get(i);
                        if (shape.containsPoint(e.getX(), e.getY())) {
                            unselectAll();
                            shape.setSelected(true);
                            movingShape = shape;
                            dragOffsetX = e.getX() - shape.x;
                            dragOffsetY = e.getY() - shape.y;
                            break;
                        }
                        
                    }
                    if(movingShape == null){
                        selectionStart = new Point(e.getX(), e.getY());
                        unselectAll(); // 取消所有已選取的物件
                    }
                    
                }
                // 在連結模式下，試著找出按下位置的連接埠
                else if (isLinkMode()) {
                    startPort = findClosestPort(e.getX(), e.getY());
                    if (startPort != null) {
                        dragPoint = new Point(e.getX(), e.getY());
                    }
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // 若在 Select 模式下，完成區域選取
                
                if ("Select".equals(currentTool) ) {
                    if (movingShape != null) {
                        movingShape = null;
                        repaint();
                    }
                    // 否則完成區域選取
                    else if (selectionStart != null) {
                        selectionBox = createSelectionBox(selectionStart.x, selectionStart.y, e.getX(), e.getY());
                        selectObjectsInArea(selectionBox);
                        selectionStart = null;
                        selectionBox = null;
                        repaint();
                    }
                }
                // 在連結模式下，放開滑鼠後嘗試建立連結
                else if (isLinkMode() && startPort != null) {
                    ConnectionPort endPort = findClosestPort(e.getX(), e.getY());
                    // 只有當終點有效，且與起點不同時才建立連結
                    if (endPort != null && endPort != startPort) {
                        
                        ConnectionLink link;
                            switch (currentTool) {
                                case "Association":
                                    link = new AssociationLink(startPort, endPort);
                                    break;
                                case "Generalization":
                                    link = new GeneralizationLink(startPort, endPort);
                                    break;
                                case "Composition":
                                    link = new CompositionLink(startPort, endPort);
                                    break;
                                default:
                                    link = null;
                            }
                            if (link != null) {
                                connections.add(link);
                                repaint();
                            }

                    }
                    startPort = null;
                    dragPoint = null;
                    repaint();
                }
            }
        });
        
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // Select 模式下更新並顯示選取區域
                if ("Select".equals(currentTool)) {
                    if (movingShape != null) {
                        // 更新移動物件的位置
                        int newX = e.getX() - dragOffsetX;
                        int newY = e.getY() - dragOffsetY;
                        if (movingShape instanceof CompositeShape) {
                            // 移動群組時，計算偏移並更新所有子物件
                            int dx = newX - movingShape.x;
                            int dy = newY - movingShape.y;
                            ((CompositeShape) movingShape).moveBy(dx, dy);
                        } else {
                            movingShape.x = newX;
                            movingShape.y = newY;
                            movingShape.updatePorts();
                        }
                        repaint();
                    } else if (selectionStart != null) {
                        selectionBox = createSelectionBox(selectionStart.x, selectionStart.y, e.getX(), e.getY());
                        repaint();
                    }
                }
                // Link 模式下，更新連結預覽線的位置
                else if (isLinkMode() && startPort != null) {
                    dragPoint = new Point(e.getX(), e.getY());
                    repaint();
                }
            }
        });
    }
    
    // 設定當前工具模式
    public void setTool(String tool) {
        this.currentTool = tool;

        if(!"Select".equals(currentTool)) 
            unselectAll();
    }
    
    // 取得新的 depth（這裡以物件數量作 mod 100）
    private int getNewDepth() {
        return shapes.size() % 100;
    }
    
    // 判斷目前工具是否屬於連結模式
    private boolean isLinkMode() {
        return currentTool.equals("Association") ||
               currentTool.equals("Generalization") ||
               currentTool.equals("Composition");
    }
    
    // 單一點選選取：取消其他選取後，若點選到物件則選取之
    private void selectSingleObject(int x, int y) {
        
        unselectAll();
        for (int i = shapes.size() - 1; i >= 0; i--) {
            Shape shape = shapes.get(i);
            if (shape.containsPoint(x, y)) {
                shape.setSelected(true);
                repaint();
                return;
            }
        }
    }
    
    // 區域選取：若物件完全落在所選區域內，則標記為選取
    private void selectObjectsInArea(Rectangle selectionArea) {
        boolean foundSelection = false;
        for (Shape shape : shapes) {
            if (selectionArea.contains(shape.x, shape.y, shape.width, shape.height)) {
                shape.setSelected(true);
                foundSelection = true;
            }
        }
        if (!foundSelection) {
            unselectAll();
        }
    }
    
    private void unselectAll() {
        for (Shape shape : shapes) {
            shape.setSelected(false);
        }
        repaint();
    }
    
    // 建立選取區域矩形
    private Rectangle createSelectionBox(int x1, int y1, int x2, int y2) {
        return new Rectangle(Math.min(x1, x2), Math.min(y1, y2), Math.abs(x2 - x1), Math.abs(y2 - y1));
    }
    
    // 依序檢查所有基本物件（排除 CompositeShape）來尋找最接近指定點的連接埠
    private ConnectionPort findClosestPort(int x, int y) {
        ConnectionPort bestPort = null;
        double bestDistance = Double.MAX_VALUE;
        for (Shape shape : shapes) {
            // 避免 composite 物件參與連結，不處理 composite
            if (shape instanceof CompositeShape) continue;
            // 如果點擊在該形狀內
            if (shape.containsPoint(x, y)) {
                // 遍歷此 shape 內所有 port，找出最近的那個
                for (ConnectionPort port : shape.ports) {
                    double distance = Math.hypot(port.x - x, port.y - y);
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        bestPort = port;
                    }
                }
            }
        }
        // 如果 bestPort 為 null，表示使用者點擊的位置不在任何基本物件範圍內
        return bestPort;
    }

    // Group 選取：將所有被選取的基本物件（非 Composite）合併成一個 CompositeShape
    public void groupSelected() {
        ArrayList<Shape> selected = new ArrayList<>();
        
        for (Shape s : shapes) {
    
            if (s.getSelected()) {
                selected.add(s);
            }
        }
        if (selected.size() < 2) {
            System.out.println("少於 2 個物件，無法群組。");
            return;
        }
        // 從畫布移除被選取的基本物件
        shapes.removeAll(selected);
        int groupDepth = getNewDepth();
        CompositeShape composite = new CompositeShape(groupDepth);
        // 加入選取物件到群組內
        for (Shape s : selected) {
            composite.addShape(s);
            s.setSelected(false);
        }
        // 可將群組設為選取狀態
        composite.setSelected(true);
        shapes.add(composite);
        repaint();
    }
    
    // Ungroup：拆散唯一選取的 CompositeShape  
    public void ungroupSelected() {
        CompositeShape group = null;
        for (Shape s : shapes) {
            if (s.getSelected() && s instanceof CompositeShape) {
                group = (CompositeShape) s;
                break;
            }
        }
        if (group == null) {
            System.out.println("沒有選取到 Composite 物件來拆散。");
            return;
        }
        shapes.remove(group);
        // 將群組內物件放回畫布
        ArrayList<Shape> children = group.getComponents();
        for (Shape s : children) {
            s.setSelected(false);
            shapes.add(s);
        }
        repaint();
    }

    public void customizeLabel() {
        // 只考慮一個被選取的基本物件 (排除 CompositeShape)
        Shape target = null;
        for (Shape s : shapes) {
            if (s.getSelected() && !(s instanceof CompositeShape)) {
                target = s;
                break;
            }
        }
        if (target == null) {
            JOptionPane.showMessageDialog(this, "請選取一個基本物件以進行 Label customization！");
            return;
        }
        LabelStyleDialog dialog = new LabelStyleDialog((Frame)SwingUtilities.getWindowAncestor(this), target);
        dialog.setVisible(true);
        if (dialog.isOkPressed()) {
            target.labelName = dialog.getLabelName();
            target.labelShape = dialog.getLabelShape();
            target.labelFontSize = dialog.getFontSize();
            target.labelBackground = dialog.getLabelColor();
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // 根據深度排序（depth 值較小者優先畫）
        shapes.sort(Comparator.comparingInt(s -> s.depth));
        for (Shape shape : shapes) {
            shape.draw(g);
        }
        for (ConnectionLink link : connections) {
            link.draw(g);
        }
        // 若有正在進行區域選取，畫出選取框
        if (selectionBox != null) {
            g.setColor(Color.GRAY);
            g.drawRect(selectionBox.x, selectionBox.y, selectionBox.width, selectionBox.height);
        }
        // 若處於連結模式且正在拖曳，畫出連結預覽線
        if (isLinkMode() && startPort != null && dragPoint != null) {
            g.setColor(Color.GRAY);
            g.drawLine(startPort.x, startPort.y, dragPoint.x, dragPoint.y);
        }
    }
}
