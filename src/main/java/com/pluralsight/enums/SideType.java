package com.pluralsight.enums;

public enum SideType {
    RED_PEPPER("Red Pepper"),
    PARMESAN("Parmesan");

    private final String name;

    SideType(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }
}
