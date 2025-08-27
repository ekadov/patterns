package com.eugene.patterns.composite.files;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemItem {

    private final String name;
    private final List<FileSystemItem> listOfItems = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void addItem(FileSystemItem item) {
        this.listOfItems.add(item);
    }

    @Override
    public long getSize() {
        long total = 0;
        for (FileSystemItem list: listOfItems) {
            total += list.getSize();
        }
        return total;
    }
}
