package com.impresion.Punto1;

public abstract class Report {
    
    public String contenido;
    public abstract void generarContenido(String contenido);
    public String getContenido(){
        return contenido;
    }
    public abstract String imprimir();
}
