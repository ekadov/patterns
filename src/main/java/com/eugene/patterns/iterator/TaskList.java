package com.eugene.patterns.iterator;

import java.util.ArrayList;
import java.util.List;

public class TaskList {
    private List<Task> tasks = new ArrayList<>();

    public void add(Task task) {
        this.tasks.add(task);
    }

    public HighPriorityIterator highPriorityIterator() {
        return new HighPriorityIterator(tasks);
    }
}
