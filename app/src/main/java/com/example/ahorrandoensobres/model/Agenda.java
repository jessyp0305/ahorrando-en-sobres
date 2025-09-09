package com.example.ahorrandoensobres.model;

public class Agenda {

    private int id;
    private String nombre;
    private String color;
    private String moneda;

    public Agenda(int id, String nombre, String color, String moneda ){
        this.id = id;
        this.nombre = nombre;
        this.color = color;
        this.moneda = moneda;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
}
