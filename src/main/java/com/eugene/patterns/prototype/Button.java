package com.eugene.patterns.prototype;

import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@AllArgsConstructor
@Setter
@Accessors(chain = true)
@ToString
public class Button implements Cloneable {
    private int height;
    private int width;
    private String text;
    private String name;
    private String color;

    @Override
    protected Button clone() throws CloneNotSupportedException {
        return (Button) super.clone();
    }
}
