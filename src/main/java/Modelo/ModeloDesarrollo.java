/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author crstc
 */
public class ModeloDesarrollo {
    private double notaSoftware;
    private double notaHardware;
    public ModeloDesarrollo(){
        
    }
    public ModeloDesarrollo(double notaSoftware, double notaHardware){
        this.notaHardware=notaHardware;
        this.notaSoftware=notaSoftware;
    }

    public double getNotaSoftware() {
        return notaSoftware;
    }

    public void setNotaSoftware(double notaSoftware) {
        this.notaSoftware = notaSoftware;
    }

    public double getNotaHardware() {
        return notaHardware;
    }

    public void setNotaHardware(double notaHardware) {
        this.notaHardware = notaHardware;
    }
    public double calcularPromedio(){
        double promedio = (notaHardware+notaSoftware)/2;
                return promedio;
    }
}

