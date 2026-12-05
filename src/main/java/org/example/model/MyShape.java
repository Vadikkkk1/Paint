package org.example.model;

import org.example.model.fill.Fill;
import org.example.model.fill.FillBehavior;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;

public class MyShape {
    private final Color color;
    private RectangularShape shape;
    private final FillBehavior fb;

    public MyShape(RectangularShape shape) {
        this(Color.GRAY, shape, new Fill());
    }

    public MyShape(Color color, RectangularShape shape, FillBehavior fb) {
        this.color = color;
        this.shape = shape;
        this.fb = fb;
    }

    public Color getColor() {
        return color;
    }

    public RectangularShape getShape() {
        return shape;
    }

    public void setShape(RectangularShape shape) {
        this.shape = shape;
    }

    public void setFrame(Point2D first, Point2D second) {
        shape.setFrameFromDiagonal(first, second);
    }

    public void setFrame(Point2D point) {
        shape.setFrame(point.getX(), point.getY(), 0, 0);
    }

    public boolean contains(Point point) {
        return shape.contains(point);
    }

    public void translate(double dx, double dy) {
        Rectangle2D frame = shape.getFrame();
        shape.setFrame(frame.getX() + dx, frame.getY() + dy,
                frame.getWidth(), frame.getHeight());
    }

    public void draw(Graphics2D g) {
        fb.draw(g, shape, color);
    }
}
