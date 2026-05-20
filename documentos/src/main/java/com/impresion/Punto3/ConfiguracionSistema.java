package com.impresion.Punto3;

import com.impresion.Punto1.Report;
import com.impresion.Punto1.ReportFactory;
import com.impresion.Punto1.ReportSender;
import com.impresion.Punto2.WaterMarkDecorator;

public class ConfiguracionSistema {
    private static ConfiguracionSistema instanceConfiguracionSistema;

    private String maracaDeAgua,formatoPorDefecto,directorio;
    ReportFactory reporteFactory =  new ReportFactory();
    ReportSender reporteSender =  new ReportSender(reporteFactory);
    
    private ConfiguracionSistema(String maracaDeAgua, String directorio, String formatoPorDefecto){
        this.maracaDeAgua = maracaDeAgua;
        this.directorio = directorio;
        this.formatoPorDefecto = formatoPorDefecto;
    }

    public static ConfiguracionSistema getInstance(String maracaDeAgua, String directorio, String formatoPorDefecto){
        if (instanceConfiguracionSistema == null){
            instanceConfiguracionSistema = new ConfiguracionSistema(maracaDeAgua,directorio,formatoPorDefecto);
        }else{
            System.out.println("Esta clase ya tienen una instancia.\n");
        }
        return instanceConfiguracionSistema;
    }
    public void setFormatoPorDefecto(String formatoString){
        this.formatoPorDefecto = formatoString;
    }
    public String getMaracaDeAgua() {
        return maracaDeAgua;
    }

    public void setMaracaDeAgua(String maracaDeAgua) {
        this.maracaDeAgua = maracaDeAgua;
    }

    public String getFormatoPorDefecto() {
        return formatoPorDefecto;
    }

    public String getDirectorio() {
        return directorio;
    }

    public void setDirectorio(String directorio) {
        this.directorio = directorio;
    }
    public void generarReporte(){
        Report report = reporteSender.enviarReporte(formatoPorDefecto,"Este reporte tiene un formato por defecto.");
        System.out.println(report.imprimir());
        report = new WaterMarkDecorator(report, directorio);
        System.out.println(report.imprimir());
    }
}
