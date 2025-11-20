package graphics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.geom.Point2D;
import java.util.ArrayList;

class Line {
    ArrayList<Point2D> points = new ArrayList<>();
}

class DrawComponent extends JComponent{
    final ArrayList<Line> lines = new ArrayList<>();
    int pointSpan = 1;
    Line currentLine = null;

    class MouseDrawListener implements MouseListener, MouseMotionListener{
        //todo
        @Override
        public void mousePressed(MouseEvent e){
            currentLine = new Line();
            currentLine.points.add(e.getPoint());
            lines.add(currentLine);
        }

        @Override
        public void mouseDragged(MouseEvent e) {
            currentLine.points.add(e.getPoint());
            repaint();
        }

        @Override
        public void mouseReleased(MouseEvent e) {currentLine = null;}

        @Override
        public void mouseMoved(MouseEvent e) {}
        @Override
        public void mouseClicked(MouseEvent e) {}
        @Override
        public void mouseEntered(MouseEvent e) {}
        @Override
        public void mouseExited(MouseEvent e) {}
    }

    public DrawComponent(){
        MouseDrawListener mouseListener = new MouseDrawListener();
        addMouseListener(mouseListener);
        addMouseMotionListener(mouseListener);
        setBackground(Color.WHITE);
    }

    public void reset(){
        //todo
        lines.clear();
        repaint();
    }

    public void paintComponent(java.awt.Graphics g){
        //todo
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);

        for (Line line : lines) {
            for (int i = 0; i < line.points.size(); i++) {
                Point2D p1 = line.points.get(i);
                int prevIndex = i - pointSpan;
                if (prevIndex >= 0) {
                    Point2D p2 = line.points.get(prevIndex);
                    g2d.drawLine((int) p1.getX(), (int) p1.getY(), (int) p2.getX(), (int) p2.getY());
                }
            }
        }
    }

    public Dimension getPreferredSize(){ return new Dimension(500,300);}
}

class ScribblePanel extends JPanel{
    private final DrawComponent drawComponent = new DrawComponent();

    public ScribblePanel(){
        //todo
        setLayout(new BorderLayout());
        add(drawComponent, BorderLayout.CENTER);

        JButton resetButton = new JButton("RESET");
        resetButton.addActionListener(e -> drawComponent.reset());
        add(resetButton, BorderLayout.SOUTH);
    }
}

public class ScribbleApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Scribble App - Mouse Event Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new ScribblePanel());
        frame.pack();
        frame.setVisible(true);
    }
}
