package com.impresion.Punto1;

public class HTMLReport extends Report {
    @Override
    public void generarContenido(String contenidoString) {
        this.contenido = contenidoString;
        imprimir();
    }
    @Override
    public String imprimir() {
        return "Reporte con formato  HTML:  " + contenido;
    }
}
