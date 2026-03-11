/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Modelo;

/**
 *
 * @author crstc
 */
public class ModeloEstudiantes {

    private String nombre;
    private int codigo;
    private double matematicas;
    private ModeloDesarrollo desarrollo;
    public ModeloEstudiantes(){}
    public ModeloEstudiantes(String nombre, int codigo, double matematicas, ModeloDesarrollo desarrollo){
        this.nombre=nombre;
        this.codigo=codigo;
        this.desarrollo=desarrollo;
        this.matematicas=matematicas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getMatematicas() {
        return matematicas;
    }

    public void setMatematicas(double matematicas) {
        this.matematicas = matematicas;
    }

    public ModeloDesarrollo getDesarrollo() {
        return desarrollo;
    }

    public void setDesarrollo(ModeloDesarrollo desarrollo) {
        this.desarrollo = desarrollo;
    }
    public double calcularDefinitiva(){
        double definitiva=desarrollo.calcularPromedio()*0.55+ matematicas*0.45;
        return definitiva;
    }
    public String obtenerResultado(){
        if (calcularDefinitiva() >= 3.5) {
            return "SI APRUEBA";
        } else {
            return "NO APRUEBA";
        }
    }
        public boolean validar() {
        return matematicas >= 0.0 && matematicas <= 5.0 && codigo >= 21000;
    }
    
}


