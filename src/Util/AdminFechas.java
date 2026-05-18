/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Util;

/**
 *
 * @author UNAH
 */
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Arkoses_as
 */
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


/**
 *
 * @author Arkoses_as
 */
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
public class AdminFechas {
    
    /**
     * Obtiene fecha actual
     * @return 
     */
    public static String getFechaActualString() {
        Date fechaActual = new Date();
        //EEE, d MMM yyyy HH:mm:ss Z
        //dd-MM-yyyy hh_mm_ss
        SimpleDateFormat format2 = new SimpleDateFormat("EEEEE, d MMMMM yyyy HH:mm:ss");
        return format2.format(fechaActual);
    }
    
     public static String DateToString(Date fecha) {
        SimpleDateFormat format2 = new SimpleDateFormat("dd/MM/yyyy");
        return format2.format(fecha);
    }
     
    public static String timeToString(LocalTime hora) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
    return hora.format(formatter);
    }
     
    /**
     * Obtener el a�o actual en formato INT
     */
    public static int getAnioActual() {
        Date fechaActual = new Date();
        SimpleDateFormat format2 = new SimpleDateFormat("yyyy");
        return Integer.parseInt(format2.format(fechaActual));
    }
    
    /**
     * Obtener el a�o de una fecha determinada
     * @param fecha que se requiere obtener el a�o
     * @return
     */
    public static int getAnio(Date fecha) {
        SimpleDateFormat format2 = new SimpleDateFormat("yyyy");
        return Integer.parseInt(format2.format(fecha));
    }
    
     /**
     * Obtiene fecha actual
     * @return 
     */
    public static Date getFechaActual() {
        Date fechaActual = new Date();
        return fechaActual;
    }
    /**
     * Obtiene la hora Actual
     * @return 
     */
    public static String getHoraActual() {
        Date fechaActual = new Date();
        SimpleDateFormat format = new SimpleDateFormat("hh:mm:ss");
        return format.format(fechaActual);
    }
/**
 * Agrega cantidad de días a una fecha determinada
 * Si cantidadDias es negativo realizará una resta
 * @param fecha
 * @param cantidadDias
 * @return 
 */
    public static java.sql.Date agregarDias(java.sql.Date fecha, int cantidadDias) {
        Calendar calendario = new GregorianCalendar();
        calendario.setTimeInMillis(fecha.getTime());
        calendario.add(Calendar.DATE, cantidadDias);
        return new java.sql.Date(calendario.getTimeInMillis());
    }
    /**
     * Realiza la resta entre dos fechas
     * @param fechaInicial
     * @param fechaFinal
     * @return Cantidad de dias
     */
    public static  int restarFechasDias(Date fechaInicial, Date fechaFinal) {
        long diferencia_ms=fechaFinal.getTime()-fechaInicial.getTime();
        double dias = Math.floor(diferencia_ms / (1000 * 60 * 60 * 24));
        return ((int) dias);
    }
 public static  int restarFechasHoras(Date fechaInicial, Date fechaFinal) {
        long diferencia_ms=fechaFinal.getTime()-fechaInicial.getTime();
        double horas = Math.floor(diferencia_ms / (1000 * 60 * 60));
        return ((int) horas);
    }
    /**
     * Realiza la resta entre dos fechas
     * @param fechaInicial
     * @param fechaFinal
     * @return Cantidad de años
     */
    public static  int restarFechasAnios(Date fechaInicial, Date fechaFinal) {
        int anios =restarFechasDias(fechaInicial,fechaFinal)/365;
        return ((int) anios);
    }
    
    public static  int diferenciaTiempo(Date fecha) {
    	 Date fechaActual = new Date();
        int anios =restarFechasDias(fecha,fechaActual)/365;
        return ((int) anios);
    }
    /**
     * Convierte de String a fecha
     * @param fechaString
     * @return 
     */
    public static java.util.Date stringToDate(String fechaString) {
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        Date fechaResult = null;
        try {
            fechaResult = format.parse(fechaString);
            return fechaResult;
        } catch (ParseException ex) {
            System.out.println("Error "+ex.getMessage());
            ex.printStackTrace();
            return null;
        }
    }
    
    /**
     * autor: Wilson Avila, Programacion II, Ing. Sistemas
     * Convierte de String a Hora
     * @param horaString
     * @return 
     */
    
    public static LocalTime stringToTime(String horaString) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
    try {
        return LocalTime.parse(horaString, formatter);
    } catch (DateTimeParseException e) {
        // Manejo de excepción en caso de que el formato sea incorrecto
        System.err.println("Error al convertir la hora: " + e.getMessage());
        return null;
    }
}
}
