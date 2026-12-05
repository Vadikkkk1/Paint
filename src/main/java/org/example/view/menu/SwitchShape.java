package org.example.view.menu;

import javax.swing.JRadioButtonMenuItem;
import org.example.model.factory.ShapeState;
import org.example.model.factory.ShapeType;

public class SwitchShape implements AppCommand {
    private final ShapeState shapeState;
    private final ShapeType shapeType;
    private final JRadioButtonMenuItem radioButton;

    public SwitchShape(ShapeState shapeState, ShapeType shapeType, JRadioButtonMenuItem radioButton) {
        this.shapeState = shapeState;
        this.shapeType = shapeType;
        this.radioButton = radioButton;
    }

    @Override
    public void execute() {
        shapeState.setShapeType(shapeType);
        if (radioButton != null) {
            radioButton.setSelected(true);
        }
    }
}
