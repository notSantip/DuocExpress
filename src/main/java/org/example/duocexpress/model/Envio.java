package org.example.duocexpress.model;

public abstract class Envio {
    private int id, costoBase;
    private double peso, largo, ancho;
    private String codigo, estado;

    public Envio(int costoBase, double peso, double largo, double ancho, String codigo, String estado) {
        this.costoBase = costoBase;
        this.peso = peso;
        this.largo = largo;
        this.ancho = ancho;
        this.codigo = codigo;
        this.estado = estado;
    }

    public Envio() {
    }

    public abstract String getTipoEnvio();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(int costoBase) {
        this.costoBase = costoBase;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getLargo() {
        return largo;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public abstract int calcularCostoTotal();

    public int getCostoTotal() {
        return calcularCostoTotal();
    }
}
