package com.eugene.patterns.composite.files;

public class Main {
    public static void main(String[] args) {
        FileSystemItem item1 = new File("file1.png", 0);
        FileSystemItem item2 = new File("file224ffggh1.png", 1233245);

        Folder folder = new Folder("folder 1");
        folder.addItem(item1);
        folder.addItem(item2);

        System.out.println(folder.getSize());
    }
}
