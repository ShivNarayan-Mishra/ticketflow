package com.ticketflow.model;

public class Resource {
    private final String name;

    public Resource(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("Resource: " + name);
    }
}