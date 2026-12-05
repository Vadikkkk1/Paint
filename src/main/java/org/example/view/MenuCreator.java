package org.example.view;

import org.example.controller.Controller;
import org.example.controller.state.UndoMachine;
import org.example.model.factory.ShapeState;
import org.example.model.factory.ShapeType;
import org.example.view.menu.AppCommand;
import org.example.view.menu.CommandActionListener;
import org.example.view.menu.SwichUndo;
import org.example.view.menu.SwitchAction;
import org.example.view.menu.SwitchColor;
import org.example.view.menu.SwitchFill;
import org.example.view.menu.SwitchRedo;
import org.example.view.menu.SwitchShape;

import javax.swing.Action;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JToolBar;
import java.awt.Color;
import java.net.URL;
import java.util.ArrayList;

public class MenuCreator {
    private static MenuCreator instanse;

    private ShapeState shapeState;
    private Controller controller;
    private JRadioButtonMenuItem squareItem;
    private JRadioButtonMenuItem circleItem;
    private JRadioButtonMenuItem fillItem;
    private JRadioButtonMenuItem noFillItem;
    private JRadioButtonMenuItem drawItem;
    private JRadioButtonMenuItem moveItem;
    private JRadioButtonMenuItem rgbItem;
    private UndoMachine undoMachine;

    private MenuCreator() {
    }

    public static MenuCreator getInstanse() {
        synchronized (MenuCreator.class) {
            if (instanse == null) {
                instanse = new MenuCreator();
            }
            return instanse;
        }
    }

    public void setShapeState(ShapeState shapeState) {
        this.shapeState = shapeState;
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setUndoMachine(UndoMachine undoMachine) {
        this.undoMachine = undoMachine;
    }

    public JMenuBar createMenu() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(createShapeMenu());
        menuBar.add(createColorMenu());
        menuBar.add(createFillMenu());
        menuBar.add(createActionMenu());
        return menuBar;
    }

    public JToolBar createToolBar(int orientation) {
        ArrayList<Action> actionList = createToolBarItems();
        JToolBar toolBar = new JToolBar(orientation);
        actionList.forEach(toolBar::add);
        return toolBar;
    }

    private ArrayList<Action> createToolBarItems() {
        ArrayList<Action> items = new ArrayList<>();

        AppCommand colorCommand = new SwitchColor(shapeState, false, Color.BLACK, rgbItem);
        items.add(new CommandActionListener("Выбор цвета", loadIcon("color_16x16.png"), colorCommand));

        AppCommand drawCommand = new SwitchAction(controller, SwitchAction.ActionType.DRAW, drawItem);
        items.add(new CommandActionListener("Рисовать", loadIcon("draw_16x16.png"), drawCommand));

        AppCommand moveCommand = new SwitchAction(controller, SwitchAction.ActionType.MOVE, moveItem);
        items.add(new CommandActionListener("Перемещать", loadIcon("move_16x16.png"), moveCommand));

        AppCommand fillCommand = new SwitchFill(true, shapeState, fillItem, noFillItem);
        items.add(new CommandActionListener("С заливкой", loadIcon("fill_16x16.png"), fillCommand));

        AppCommand noFillCommand = new SwitchFill(false, shapeState, fillItem, noFillItem);
        items.add(new CommandActionListener("Без заливки", loadIcon("no_fill_16x16.png"), noFillCommand));

        AppCommand rectCommand = new SwitchShape(shapeState, ShapeType.RECTANGULAR_SHAPE, squareItem);
        items.add(new CommandActionListener("Прямоугольник", loadIcon("rectangular_16x16.png"), rectCommand));

        AppCommand ellipseCommand = new SwitchShape(shapeState, ShapeType.ELLIPSE_SHAPE, circleItem);
        items.add(new CommandActionListener("Эллипс", loadIcon("ellipse_16x16.png"), ellipseCommand));

        CommandActionListener undoAction = new CommandActionListener(
                "Отменить", loadIcon("undo_16x16.png"), new SwichUndo(undoMachine));
        CommandActionListener redoAction = new CommandActionListener(
                "Повторить", loadIcon("redo_16x16.png"), new SwitchRedo(undoMachine));

        items.add(undoAction);
        items.add(redoAction);

        undoMachine.setButtons(undoAction, redoAction);

        return items;
    }

    private JMenu createFillMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu fillMenu = new JMenu("Заливка");

        fillItem = new JRadioButtonMenuItem("С заливкой", true);
        noFillItem = new JRadioButtonMenuItem("Без заливки", false);
        fillItem.addActionListener(new CommandActionListener(new SwitchFill(true, shapeState, fillItem, noFillItem)));
        noFillItem.addActionListener(new CommandActionListener(new SwitchFill(false, shapeState, fillItem, noFillItem)));
        fillMenu.add(fillItem);
        group.add(fillItem);

        fillMenu.add(noFillItem);
        group.add(noFillItem);

        return fillMenu;
    }

    private JMenu createColorMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu colorMenu = new JMenu("Цвет");

        JRadioButtonMenuItem redItem = new JRadioButtonMenuItem("Красный", true);
        redItem.addActionListener(new CommandActionListener(new SwitchColor(shapeState, true, Color.RED, redItem)));
        colorMenu.add(redItem);
        group.add(redItem);

        JRadioButtonMenuItem blueItem = new JRadioButtonMenuItem("Синий", false);
        blueItem.addActionListener(new CommandActionListener(new SwitchColor(shapeState, true, Color.BLUE, blueItem)));
        colorMenu.add(blueItem);
        group.add(blueItem);

        rgbItem = new JRadioButtonMenuItem("Выбор цвета");
        rgbItem.setIcon(loadIcon("color_16x16.png"));
        rgbItem.addActionListener(new CommandActionListener(new SwitchColor(shapeState, false, Color.BLACK, rgbItem)));
        colorMenu.add(rgbItem);
        group.add(rgbItem);

        return colorMenu;
    }

    private JMenu createShapeMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu shapeMenu = new JMenu("Фигура");

        squareItem = new JRadioButtonMenuItem("Прямоугольник", true);
        squareItem.setIcon(loadIcon("rectangular_16x16.png"));
        circleItem = new JRadioButtonMenuItem("Эллипс", false);
        circleItem.setIcon(loadIcon("ellipse_16x16.png"));
        squareItem.addActionListener(new CommandActionListener(
                new SwitchShape(shapeState, ShapeType.RECTANGULAR_SHAPE, squareItem)));
        circleItem.addActionListener(new CommandActionListener(
                new SwitchShape(shapeState, ShapeType.ELLIPSE_SHAPE, circleItem)));

        shapeMenu.add(squareItem);
        shapeMenu.add(circleItem);
        group.add(squareItem);
        group.add(circleItem);

        return shapeMenu;
    }

    private JMenu createActionMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu actionMenu = new JMenu("Действие");

        drawItem = new JRadioButtonMenuItem("Рисовать", true);
        drawItem.addActionListener(new CommandActionListener(
                new SwitchAction(controller, SwitchAction.ActionType.DRAW, drawItem)));
        actionMenu.add(drawItem);
        group.add(drawItem);

        moveItem = new JRadioButtonMenuItem("Перемещать", false);
        moveItem.addActionListener(new CommandActionListener(
                new SwitchAction(controller, SwitchAction.ActionType.MOVE, moveItem)));
        actionMenu.add(moveItem);
        group.add(moveItem);

        return actionMenu;
    }

    private ImageIcon loadIcon(String name) {
        URL url = getClass().getClassLoader().getResource("ico/" + name);
        return url == null ? null : new ImageIcon(url);
    }
}
