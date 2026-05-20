package com.impresion;
import com.impresion.Punto1.ExcelReport;
import com.impresion.Punto1.HTMLReport;
import com.impresion.Punto1.PDFReport;
import com.impresion.Punto1.Report;
import com.impresion.Punto1.ReportFactory;
import com.impresion.Punto1.ReportSender;
import com.impresion.Punto2.FooterDecorator;
import com.impresion.Punto2.HeadingDecorator;
import com.impresion.Punto2.WaterMarkDecorator;
import com.impresion.Punto3.ConfiguracionSistema;

public class Main {
    public static void main(String[] args) {
        //declaración de variables
        ConfiguracionSistema configuracionSistema = ConfiguracionSistema.getInstance(" nano banana ?", "Habemus problemas", "HTML");  
        ReportFactory reporteFactory = new ReportFactory();
        ReportSender reporteSender = new ReportSender(reporteFactory);
        Report reporteHTML = new HTMLReport();
        Report Excel = new ExcelReport();
        Report PDF = new PDFReport();

        System.out.println("\nPrimer punto: ");
        reporteHTML = reporteSender.enviarReporte("HTML", "Reporto el 523 a mi 520 seguro");
        System.out.println(reporteHTML.imprimir());

        Excel = reporteSender.enviarReporte("Excel", "Estado de la economia actual debido al estrecho de ormuz");
        System.out.println(Excel.imprimir());
        PDF =  reporteSender.enviarReporte("PDF", " Reportes bimestrales de ganancias y perdidas.");
        System.out.println(PDF.imprimir());


        System.out.println("\nSegundo punto");
        reporteHTML = new HeadingDecorator(reporteHTML, " Cambios generales en la aplicacion");
        System.out.println(reporteHTML.imprimir());
        Excel = new FooterDecorator(Excel, "Tenemos problemas de impresion");
        System.out.println(Excel.imprimir());
        PDF = new WaterMarkDecorator(PDF, " nano banana ?");
        System.out.println(PDF.imprimir());
        
        System.out.println("\nTercer Punto");
        configuracionSistema.generarReporte();
        ConfiguracionSistema reiniciarSistema = ConfiguracionSistema.getInstance(null, null, null);

    }
}
