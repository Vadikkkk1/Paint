package org.example.view.menu;

import org.example.controller.Controller;

import javax.swing.JRadioButtonMenuItem;

public class SwitchAction implements AppCommand {
    public enum ActionType {
        DRAW, MOVE
    }

    private final Controller controller;
    private final ActionType actionType;
    private final JRadioButtonMenuItem radioButton;

    public SwitchAction(Controller controller, ActionType actionType, JRadioButtonMenuItem radioButton) {
        this.controller = controller;
        this.actionType = actionType;
        this.radioButton = radioButton;
    }

    @Override
    public void execute() {
        switch (actionType) {
            case DRAW:
                controller.switchActionDraw();
                break;
            case MOVE:
                controller.switchActionMove();
                break;
            default:
                break;
        }
        if (radioButton != null) {
            radioButton.setSelected(true);
        }
    }
}
