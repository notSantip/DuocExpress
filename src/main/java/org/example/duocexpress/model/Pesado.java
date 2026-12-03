package org.example.duocexpress.model;

public class Pesado extends Envio{
    private static final String TIPO = "Pesado";
    private int costoPorKg;
    private boolean requiereMaquina;

    public Pesado(int costoBase, double peso, double largo, double ancho, String codigo, String estado, int costoPorKg, boolean requiereMaquina) {
        super(costoBase, peso, largo, ancho, codigo, estado);
        this.costoPorKg = costoPorKg;
        this.requiereMaquina = requiereMaquina;
    }

    public Pesado() {
    }

    public boolean isRequiereMaquina() {
        return requiereMaquina;
    }

    public void setRequiereMaquina(boolean requiereMaquina) {
        this.requiereMaquina = requiereMaquina;
    }

    public int getCostoPorKg() {
        return costoPorKg;
    }

    public void setCostoPorKg(int costoPorKg) {
        this.costoPorKg = costoPorKg;
    }

    @Override
    public String getTipoEnvio(){
        return "Pesado";
    }

    @Override
    public int calcularCostoTotal() {
        int costoTotal = (int) (getCostoBase() + getPeso() * costoPorKg);
        return costoTotal;
    }

}
