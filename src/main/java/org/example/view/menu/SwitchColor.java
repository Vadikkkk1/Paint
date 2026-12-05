package org.example.view.menu;

import org.example.model.factory.ShapeState;

import javax.swing.JColorChooser;
import javax.swing.JRadioButtonMenuItem;
import java.awt.Color;

public class SwitchColor implements AppCommand {
    private final ShapeState shapeState;
    private final boolean useDefault;
    private final Color defaultColor;
    private final JRadioButtonMenuItem radioButton;

    public SwitchColor(ShapeState shapeState, boolean useDefault, Color defaultColor,
                       JRadioButtonMenuItem radioButton) {
        this.shapeState = shapeState;
        this.useDefault = useDefault;
        this.defaultColor = defaultColor;
        this.radioButton = radioButton;
    }

    @Override
    public void execute() {
        Color color = useDefault
                ? defaultColor
                : JColorChooser.showDialog(null, "Выбор цвета", shapeState.getColor());
        // Отмена диалога не должна сбрасывать цвет и отмечать пункт выбранным.
        if (color == null) {
            return;
        }
        shapeState.setColor(color);
        if (radioButton != null) {
            radioButton.setSelected(true);
        }
    }
}
