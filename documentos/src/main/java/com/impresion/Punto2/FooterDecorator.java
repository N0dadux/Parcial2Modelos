package com.impresion.Punto2;

import com.impresion.Punto1.Report;

public class FooterDecorator extends ReportDecorator{
    public FooterDecorator(Report reporte, String contenido) {
        this.report = reporte;
    }
    @Override
    public String getContenido() {
        return this.report.getContenido() + this.contenido;
    }
    @Override
    public void generarContenido(String contenido) {
        this.contenido = contenido;
    }
    @Override
    public String imprimir() {
        return this.contenido;
    }
}
