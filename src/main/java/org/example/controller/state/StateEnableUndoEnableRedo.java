package org.example.controller.state;

import org.example.controller.action.AppAction;

import java.util.LinkedList;

public class StateEnableUndoEnableRedo extends UndoRedoState {

    public StateEnableUndoEnableRedo(LinkedList<AppAction> undoActivityList, LinkedList<AppAction> redoActivityList) {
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
        return this;
    }

    @Override
    public UndoRedoState redo() {
        LinkedList<AppAction> undoActivityList = getUndoActivityList();
        LinkedList<AppAction> redoActivityList = getRedoActivityList();

        AppAction action = redoActivityList.pollLast();

        if (action != null) {
            undoActivityList.add(action);
            action.execute();
        }

        if (redoActivityList.isEmpty()) {
            return new StateEnableUndoDisableRedo(undoActivityList, redoActivityList);
        }
        return this;
    }
}
