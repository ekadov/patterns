package com.eugene.patterns.iterator;

public class Main {
    public static void main(String[] args) {
        TaskList list = new TaskList();
        list.add(new Task("Drink Coffee", "low"));
        list.add(new Task("To answer email", "medium"));
        list.add(new Task("To sleep", "high"));
        list.add(new Task("To work", "high"));

        HighPriorityIterator highPriorityIterator = list.highPriorityIterator();

        System.out.println("High priority tasks:");
        while (highPriorityIterator.hasNext()) {
            Task task = highPriorityIterator.next();
            System.out.println("Done the task: " + task.getDescription());
        }
    }
}
