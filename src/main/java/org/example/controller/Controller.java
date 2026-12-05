package org.example.controller;

import org.example.controller.action.ActionDraw;
import org.example.controller.action.ActionMove;
import org.example.controller.action.AppAction;
import org.example.controller.state.UndoMachine;
import org.example.model.Model;
import org.example.model.factory.ShapeState;
import org.example.model.factory.ShapeType;
import org.example.view.MenuCreator;
import org.example.view.MyFrame;
import org.example.view.MyPanel;

import javax.swing.JMenuBar;
import javax.swing.JToolBar;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Point;

public class Controller {

    private static Controller instance;
    private final Model model;
    private final MyFrame frame;
    private final MyPanel panel;
    private final UndoMachine undoMachine = new UndoMachine();
    private final ShapeState shapeState;
    private AppAction action;
    private boolean drawMode = true;

    private Controller() {
        model = new Model();
        panel = new MyPanel(this);
        model.addObserver(panel);
        frame = new MyFrame();
        shapeState = new ShapeState(ShapeType.RECTANGULAR_SHAPE, Color.RED, true);

        MenuCreator menuCreator = MenuCreator.getInstanse();
        menuCreator.setController(this);
        menuCreator.setShapeState(shapeState);
        JMenuBar menuBar = menuCreator.createMenu();
        menuCreator.setUndoMachine(undoMachine);
        frame.setJMenuBar(menuBar);

        JToolBar toolBar = menuCreator.createToolBar(JToolBar.VERTICAL);
        frame.add(toolBar, BorderLayout.EAST);

        frame.setPanel(panel);
        panel.revalidate();
        panel.repaint();
    }

    public static synchronized Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public void mousePressed(Point point) {
        action = drawMode ? new ActionDraw(model, shapeState) : new ActionMove(model);
        action.mousePressed(point);
        undoMachine.setBusy(true);
    }

    public void mouseDragged(Point point) {
        if (action != null) {
            action.mouseDragged(point);
        }
    }

    public void mouseReleased(Point point) {
        if (action != null) {
            if (action.mouseReleased(point)) {
                undoMachine.add(action);
            }
            action = null;
        }
        undoMachine.setBusy(false);
        undoMachine.updateButtons();
    }

    public void draw(java.awt.Graphics2D g2) {
        model.draw(g2);
    }

    public void switchActionDraw() {
        drawMode = true;
    }

    public void switchActionMove() {
        drawMode = false;
    }

    public Model getModel() {
        return model;
    }

    public ShapeState getShapeState() {
        return shapeState;
    }

    public UndoMachine getUndoMachine() {
        return undoMachine;
    }
}
