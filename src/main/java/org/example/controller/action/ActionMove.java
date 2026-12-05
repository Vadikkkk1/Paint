package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;

import java.awt.Point;

public class ActionMove implements AppAction {
    private final Model model;
    private MyShape movingShape;
    private Point lastPoint;
    private double totalDx;
    private double totalDy;

    public ActionMove(Model model) {
        this.model = model;
    }

    @Override
    public void mousePressed(Point point) {
        movingShape = model.findShape(point);
        lastPoint = point;
        totalDx = 0;
        totalDy = 0;
    }

    @Override
    public void mouseDragged(Point point) {
        if (movingShape != null && lastPoint != null) {
            double dx = point.getX() - lastPoint.getX();
            double dy = point.getY() - lastPoint.getY();
            model.moveShape(movingShape, dx, dy);
            totalDx += dx;
            totalDy += dy;
            lastPoint = point;
        }
    }

    @Override
    public boolean mouseReleased(Point point) {
        mouseDragged(point);
        return movingShape != null && (totalDx != 0 || totalDy != 0);
    }

    @Override
    public void execute() {
        model.moveShape(movingShape, totalDx, totalDy);
    }

    @Override
    public void unexecute() {
        model.moveShape(movingShape, -totalDx, -totalDy);
    }
}
