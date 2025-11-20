package shapes;


import geometry.Vec2d;

import java.util.ArrayList;

public class Polygon extends MovableShape {
    ArrayList<Vec2d> vertices;

    public Polygon(Vec2d p, ArrayList<Vec2d> vertices) {
        super(p);
        this.vertices = vertices;
    }

    public double area() {
        //todo: implement using the shoelace formula
        double sum = 0.0;
        for (int i = 0; i < vertices.size(); i++) {
            Vec2d current = vertices.get(i);
            Vec2d next = vertices.get((i + 1) % vertices.size());
            sum += current.x() * next.y() - current.y() * next.x();
        }
        return Math.abs(sum) / 2.0;
    }

    public double perimeter() {
        //todo: implement by summing the lengths of the edges
        double sum = 0.0;
        for (int i = 0; i < vertices.size(); i++) {
            Vec2d current = vertices.get(i);
            Vec2d next = vertices.get((i + 1) % vertices.size());
            sum += current.distance(next);
        }
        return sum;
    }
}
