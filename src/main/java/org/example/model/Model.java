package org.example.model;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Model extends Observable {

    private final List<MyShape> shapeList;
    private MyShape drawableShape;

    public Model() {
        this.shapeList = new ArrayList<>();
    }

    public List<MyShape> getShapeList() {
        return shapeList;
    }

    public void addShape(MyShape shape) {
        shapeList.add(shape);
        update();
    }

    public void removeShape(MyShape shape) {
        shapeList.remove(shape);

        if (drawableShape == shape) {
            drawableShape = null;
        }

        update();
    }

    public void setDrawableShape(MyShape shape) {
        drawableShape = shape;
    }

    public void changeShape(Point2D first, Point2D second) {
        if (drawableShape == null) {
            return;
        }
        drawableShape.setFrame(first, second);
        update();
    }

    public MyShape findShape(Point point) {
        for (int i = shapeList.size() - 1; i >= 0; i--) {
            MyShape shape = shapeList.get(i);
            if (shape.contains(point)) {
                return shape;
            }
        }
        return null;
    }

    public void moveShape(MyShape shape, double dx, double dy) {
        if (shape == null) {
            return;
        }
        shape.translate(dx, dy);
        update();
    }

    public void draw(Graphics2D g) {
        shapeList.forEach(shape -> shape.draw(g));
    }

    // Без setChanged() notifyObservers() ничего не сделает —
    // это частая причина «холст не обновляется».
    public void update() {
        setChanged();
        notifyObservers();
    }
}
