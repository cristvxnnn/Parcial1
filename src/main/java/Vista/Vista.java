/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.JOptionPane;

/**
 *
 * @author crstc
 */
public class Vista {
        public int mostrarMenu(){
        String menu= """
                     =========MENU PRINCIPAL=========
                     1. Definir Cantidad de Estudiantes 
                     2. Agregar Estudiantes Y Notas
                     3. Resultados Definitivos
                     4. Lista Estudiantes
                     5. Incrementar Nota Desarrollo
                     6. Modificar Nota
                     7. Salir
                     
                     Elige una opción:
                     """;
        return Integer.parseInt(JOptionPane.showInputDialog(menu));
    }
    public String pedirNombre() {
        return JOptionPane.showInputDialog("Ingrese el nombre del estudiante:");
    }

    public int pedirCodigo() {
        return Integer.parseInt(JOptionPane.showInputDialog("Ingrese el Código código (Número superior a 21000):"));
    }
    
    public double pedirNotaS() {
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese la Nota de Software (0.0-5.0):"));
    }
    public double pedirNotaD() {    
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese la Nota de Hardware (0.0-5.0):"));
    }
    public double pedirNotaM() {    
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese la Nota de Matemáticas (0.0-5.0):"));
    }
    
    public int pedirCantidadTotal() {
        return Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos estudiantes manejará el sistema?"));
    }
    
    public double pedirNotaLimite() {
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese una Nota Limite(0.0-4.9):"));
    }
    
    public double pedirIncremento() {
        return Double.parseDouble(JOptionPane.showInputDialog("Ingrese un Valor para Incrementar la Nota de Desarrollo (0.0-0.5):"));
    }
        public int modificarNotta() {
        return Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo del estudiante a modificar su respectiva nota:"));
    }

    // Método genérico para mostrar cualquier mensaje
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
    
}
