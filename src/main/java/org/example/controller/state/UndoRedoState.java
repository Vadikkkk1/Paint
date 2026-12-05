package org.example.controller.state;

import org.example.controller.action.AppAction;

import java.util.LinkedList;

public abstract class UndoRedoState {
    private static final int MAX_UNDO = 50;

    private final LinkedList<AppAction> undoActivityList;
    private final LinkedList<AppAction> redoActivityList;

    protected UndoRedoState(LinkedList<AppAction> undoActivityList, LinkedList<AppAction> redoActivityList) {
        this.undoActivityList = undoActivityList;
        this.redoActivityList = redoActivityList;
    }

    public abstract UndoRedoState undo();

    public abstract UndoRedoState redo();

    public LinkedList<AppAction> getUndoActivityList() {
        return undoActivityList;
    }

    public LinkedList<AppAction> getRedoActivityList() {
        return redoActivityList;
    }

    public void clearHistory() {
        redoActivityList.clear();
    }

    public void addAction(AppAction action) {
        if (undoActivityList.size() >= MAX_UNDO) {
            undoActivityList.removeFirst();
        }
        undoActivityList.add(action);
    }
}
