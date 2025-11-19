package com.moubassher.icons_gallery;

import org.kordamp.ikonli.javafx.FontIcon;

public class Icon {

    private String name, enumName, library;

    public Icon(String name, String enumName, String library) {
        this.name = name;
        this.enumName = enumName;
        this.library = library;
    }

    public String getName() {
        return name;
    }

    public String getEnumName() {
        return enumName;
    }

    public String getLibrary() {
        return library;
    }
}
