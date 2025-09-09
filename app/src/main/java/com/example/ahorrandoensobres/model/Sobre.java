package com.example.ahorrandoensobres.model;

public class Sobre {

    private int id;
    private int agendaId; // Relación con Agenda
    private String nombre;
    private double presupuesto;
    private double saldoActual;

    public Sobre(int id, int agendaId, String nombre, double presupuesto, double saldoActual) {
        this.id = id;
        this.agendaId = agendaId;
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.saldoActual = saldoActual;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAgendaId() {
        return agendaId;
    }

    public void setAgendaId(int agendaId) {
        this.agendaId = agendaId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public void setSaldoActual(double saldoActual) {
        this.saldoActual = saldoActual;
    }
}
