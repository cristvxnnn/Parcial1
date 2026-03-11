/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author crstc
 */
public class ModeloDesarrolloTest {
    
    @Test
    public void testCalcularPromedio(){
        ModeloDesarrollo d = new ModeloDesarrollo(4.0, 2.0);
        assertEquals(3.0, d.calcularPromedio());
    }
    
    @Test
    public void testCalcularPromedioIguales(){
        ModeloDesarrollo d = new ModeloDesarrollo(3.0, 3.0);
        assertEquals(3.0, d.calcularPromedio());
    }
}
