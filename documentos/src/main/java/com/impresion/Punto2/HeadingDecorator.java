package com.impresion.Punto2;

import com.impresion.Punto1.Report;

public class HeadingDecorator extends ReportDecorator {
    
    public HeadingDecorator(Report reporte,String contenido){
        this.report = reporte;
        this.contenido = contenido;
    }

    @Override
    public String getContenido() {
        return this.report.getContenido() + this.contenido;
    }
    public String imprimir() {
        return this.report.imprimir() + this.contenido;    
    }

    @Override
    public void generarContenido(String contenido) {
        this.contenido += contenido;
    }
}
