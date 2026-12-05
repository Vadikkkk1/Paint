package org.example.controller.state;

import org.example.controller.action.AppAction;

import java.util.LinkedList;

public class StateEnableUndoDisableRedo extends UndoRedoState {

    public StateEnableUndoDisableRedo(LinkedList<AppAction> undoActivityList, LinkedList<AppAction> redoActivityList) {
        super(undoActivityList, redoActivityList);
    }

    @Override
    public UndoRedoState undo() {
        LinkedList<AppAction> undoActivityList = getUndoActivityList();
        LinkedList<AppAction> redoActivityList = getRedoActivityList();

        AppAction action = undoActivityList.pollLast();

        if (action != null) {
            redoActivityList.add(action);
            action.unexecute();
        }

        if (undoActivityList.isEmpty()) {
            return new StateDisableUndoEnableRedo(undoActivityList, redoActivityList);
        }

        return new StateEnableUndoEnableRedo(undoActivityList, redoActivityList);
    }

    @Override
    public UndoRedoState redo() {
        return this;
    }
}
