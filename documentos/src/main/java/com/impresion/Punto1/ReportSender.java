package com.impresion.Punto1;

public class ReportSender{
    ReportFactory reportFactory;

    public ReportSender(ReportFactory reportFactory){
        this.reportFactory = reportFactory;
    }

    public Report enviarReporte(String tipoReporte, String contenido){
        
        Report report;
        report = reportFactory.creaReporte(tipoReporte);
        report.generarContenido(contenido);

        return report;
    }
}
