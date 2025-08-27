package com.eugene.patterns.iterator;

import java.util.Iterator;
import java.util.List;

public class HighPriorityIterator implements Iterator<Task> {

    private List<Task> tasks;
    private int index = 0;

    public HighPriorityIterator(List<Task> tasks) {
        this.tasks = tasks;
        moveToNextHighPriority();
    }

    private void moveToNextHighPriority() {
        while (index < tasks.size() && !tasks.get(index).getPriority().equalsIgnoreCase("high")) {
            index++;
        }
    }

    @Override
    public boolean hasNext() {
        return index < tasks.size();
    }

    @Override
    public Task next() {
        Task current = tasks.get(index);
        index++;
        moveToNextHighPriority();
        return current;
    }
}
