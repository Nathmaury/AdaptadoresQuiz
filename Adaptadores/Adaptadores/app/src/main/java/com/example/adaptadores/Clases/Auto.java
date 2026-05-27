package com.example.adaptadores.Clases;

public class Auto {

    private String imagen1;
    private String imagen2;
    private String modelo;
    private String marca;
    private String color;
    private String peso;

    public Auto(String imagen1, String imagen2, String modelo, String marca, String color, String peso) {
        this.imagen1 = imagen1;
        this.imagen2 = imagen2;
        this.modelo = modelo;
        this.marca = marca;
        this.color = color;
        this.peso = peso;
    }

    public String getImagen1() {
        return imagen1;
    }

    public String getImagen2() {
        return imagen2;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getColor() {
        return color;
    }

    public String getPeso() {
        return peso;
    }
}
