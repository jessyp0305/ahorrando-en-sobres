package com.example.ahorrandoensobres.model;

public class Movimiento {

    private int id;
    private int sobreId; // Relación con el Sobre
    private String tipo; // "GASTO" o "INGRESO"
    private double importe;
    private String fecha;
    private String nota;

    public Movimiento(int id, int sobreId, String tipo, double importe, String fecha, String nota) {
        this.id = id;
        this.sobreId = sobreId;
        this.tipo = tipo;
        this.importe = importe;
        this.fecha = fecha;
        this.nota = nota;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSobreId() {
        return sobreId;
    }

    public void setSobreId(int sobreId) {
        this.sobreId = sobreId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }
}
