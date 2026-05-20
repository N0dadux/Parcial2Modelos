package com.impresion.Punto1;

public class ReportFactory  {
    
    
    public Report creaReporte(String tipoReporte){
        Report reporte = null;
        
        if(tipoReporte.equals("HTML")){
            reporte = new HTMLReport();
        }else if(tipoReporte.equals("Excel")){
            reporte = new ExcelReport();
        }else if (tipoReporte.equals("PDF")) {
            reporte = new PDFReport();
        }
        return reporte;
    }

}
