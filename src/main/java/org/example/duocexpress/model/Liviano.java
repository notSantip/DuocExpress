package org.example.duocexpress.model;

public class Liviano extends Envio implements RetirableEnTienda{
    private int nivelPrioridad;
    private boolean retiroEnTienda;

    public Liviano(int costoBase, double peso, double largo, double ancho, String codigo, String estado, int nivelPrioridad, boolean retiroEnTienda) {
        super(costoBase, peso, largo, ancho, codigo, estado);
        this.nivelPrioridad = nivelPrioridad;
        this.retiroEnTienda = retiroEnTienda;
    }

    public Liviano() {
    }

    public int getNivelPrioridad() {
        return nivelPrioridad;
    }

    public void setNivelPrioridad(int nivelPrioridad) {
        this.nivelPrioridad = nivelPrioridad;
    }

    @Override
    public boolean isRetiroEnTienda() {
        return retiroEnTienda;
    }

    @Override
    public void setRetiroEnTienda(boolean retiroEnTienda) {
        this.retiroEnTienda = retiroEnTienda;
    }

    @Override
    public int calcularCostoTotal(int costoBase) {
        int costoTotal = (int) (costoBase + getPeso() * 250);
        return costoTotal;
    }
}
