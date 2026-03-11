/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;
import Modelo.ModeloDesarrollo;
import Modelo.ModeloEstudiantes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author crstc
 */
public class ModeloEstudiantesTest {
    
    @Test
    public void testCalcularDefinitiva(){
        ModeloDesarrollo d = new ModeloDesarrollo(4.0, 4.0);
        ModeloEstudiantes e = new ModeloEstudiantes("Juan", 21001, 3.0, d);
        assertEquals(3.55, e.calcularDefinitiva(), 0.01);
    }
    
    @Test
    public void testObtenerResultadoAprueba(){
        ModeloDesarrollo d = new ModeloDesarrollo(4.0, 4.0);
        ModeloEstudiantes e = new ModeloEstudiantes("Juan", 21001, 3.0, d);
        assertEquals("SI APRUEBA", e.obtenerResultado());
    }
    
    @Test
    public void testObtenerResultadoNoAprueba(){
        ModeloDesarrollo d = new ModeloDesarrollo(1.0, 1.0);
        ModeloEstudiantes e = new ModeloEstudiantes("Juan", 21001, 1.0, d);
        assertEquals("NO APRUEBA", e.obtenerResultado());
    }
    
    @Test
    public void testValidar(){
        ModeloDesarrollo d = new ModeloDesarrollo(3.0, 3.0);
        ModeloEstudiantes e = new ModeloEstudiantes("Juan", 21001, 3.0, d);
        assertEquals(true, e.validar());
    }
    
    @Test
    public void testValidarCodigoInvalido(){
        ModeloDesarrollo d = new ModeloDesarrollo(3.0, 3.0);
        ModeloEstudiantes e = new ModeloEstudiantes("Juan", 100, 3.0, d);
        assertEquals(false, e.validar());
    }
    
}
