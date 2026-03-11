/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Vista.Vista;
import Modelo.ModeloEstudiantes;
import Modelo.ModeloDesarrollo;

/**
 *
 * @author crstc
 */
public class Controlador {

    private Vista vista;
    private ModeloEstudiantes[] estudiantes;
    private int contador;

    public Controlador(Vista vista) {
        this.vista = vista;
        this.estudiantes = new ModeloEstudiantes[1];
        this.contador = 0;

    }

    public void iniciar() {
        int opc;
        do {
            opc = vista.mostrarMenu();
            switch (opc) {
                case 1:
                    definirCantidadEst();
                    break;
                case 2:
                    agregarEstudiantesyNotas();
                    break;
                case 3:
                    mostrarResultados();
                    break;
                case 4:
                    listaEstudiantes();
                    break;
                case 5:
                    incrementarNota();
                    break;
                case 6:
                    modificarNota();
                    break;
                case 7:
                    vista.mostrarMensaje("Saliendo...");
                    break;
                default:
                    vista.mostrarMensaje("Opcion Invalidad...");

            }
        } while (opc != 7);
    }

    private void definirCantidadEst() {
        int cantEstudiantes = vista.pedirCantidadTotal();
        estudiantes = new ModeloEstudiantes[cantEstudiantes];
        contador = 0;
        vista.mostrarMensaje("Fueron configurados: " + cantEstudiantes + " estudiantes");
    }

    private void agregarEstudiantesyNotas() {
        for (int i = 0; i < estudiantes.length; i++) {
            String nombre = vista.pedirNombre();
            if (nombre.isEmpty()) {
                vista.mostrarMensaje("Porfavor escribir un nombre...");
                return;
            }
            int codigo = vista.pedirCodigo();
            if (codigo < 21000) {
                vista.mostrarMensaje("Por favor ingresar un codigo mayor o igual a 21000");
                return;
            }
            double notaS = vista.pedirNotaS();
            if (notaS < 0.0 || notaS > 5.0) {
                vista.mostrarMensaje("Por favor ingrese una nota que este entre 0.0 y 5.0");
                return;
            }
            double notaD = vista.pedirNotaD();
            if (notaD < 0.0 || notaD > 5.0) {
                vista.mostrarMensaje("Por favor ingrese una nota que este entre 0.0 y 5.0");
                return;
            }
            double notaM = vista.pedirNotaM();
            if (notaM < 0.0 || notaM > 5.0) {
                vista.mostrarMensaje("Por favor ingrese una nota que este entre 0.0 y 5.0");
                return;
            }
            ModeloDesarrollo desarrollo = new ModeloDesarrollo(notaS, notaD);
            ModeloEstudiantes nuevo = new ModeloEstudiantes(nombre, codigo, notaM, desarrollo);
            estudiantes[contador] = nuevo;
            contador++;
        }
    }

    private void mostrarResultados() {
        if (estudiantes == null) {
            vista.mostrarMensaje("Primero agregue los estudiantes");
            return;
        }
        for (int i = 0; i < contador - 1; i++) {
            for (int j = 0; j < contador - 1 - i; j++) {
                if (estudiantes[j].calcularDefinitiva() > estudiantes[j + 1].calcularDefinitiva()) {
                    ModeloEstudiantes temp = estudiantes[j];
                    estudiantes[j] = estudiantes[j + 1];
                    estudiantes[j + 1] = temp;
                }
            }
        }
        String lista = "Resultados:\n";
        for (int i = 0; i < contador; i++) {
            lista += "Nombre: " + estudiantes[i].getNombre() + "\n";
            lista += "Codigo: "+estudiantes[i].getCodigo()+"\n";
            lista += "Definitiva: " + estudiantes[i].calcularDefinitiva() + "\n";
            lista += "Resultado: " + estudiantes[i].obtenerResultado() + "\n";
            lista += "---\n";

        }
        vista.mostrarMensaje(lista);
    }

    private void listaEstudiantes() {
        if (contador == 0) {
            vista.mostrarMensaje("No hay estudiantes registrados.");
            return;
        }
        double notaLimite = vista.pedirNotaLimite();
        if (notaLimite < 0.0 || notaLimite > 4.9) {
            vista.mostrarMensaje("Ingrese una nota limite valida");
            return;
        }
        String lista = "Los siguientes estudiantes tienen una nota definitiva superior a: " + notaLimite + ":\n\n";
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            double definitiva = estudiantes[i].calcularDefinitiva();
            if (definitiva > notaLimite) {
                lista += "====================================================\n";
                lista += "Codigo del estudiante: " + estudiantes[i].getCodigo() + "\n";
                lista += "Nombre del estudiante: " + estudiantes[i].getNombre() + "\n";
                lista += "Definitiva del Estudiante: " + definitiva + "\n";
                lista += "====================================================\n";
                encontrado = true;
            }
        }
        if (!encontrado) {
            lista += "No hay estudiantes con una definitivas MAYOR a la nota limite ingresada";
        }
        vista.mostrarMensaje(lista);
    }

    private void incrementarNota() {
        if (contador == 0) {
            vista.mostrarMensaje("No hay estudiantes registrados.");
            return;
        }
        double incrementoNota = vista.pedirIncremento();
        if (incrementoNota < 0.0 || incrementoNota > 0.5) {
            vista.mostrarMensaje("Ingrese un incremento valido");
            return;
        }
        for (int i = 0; i < contador; i++) {
            double notaActualS = estudiantes[i].getDesarrollo().getNotaSoftware();
            double notaActualH = estudiantes[i].getDesarrollo().getNotaHardware();
            double notaNuevaS = notaActualS + incrementoNota;
            double notaNuevaH = notaActualH + incrementoNota;

            if (notaNuevaS > 5.0) {
                notaNuevaS = 5.0;
            }
            if (notaNuevaH > 5.0) {
                notaNuevaH = 5.0;
            }
            estudiantes[i].getDesarrollo().setNotaSoftware(notaNuevaS);
            estudiantes[i].getDesarrollo().setNotaHardware(notaNuevaH);

        }

    }

    private void modificarNota() {
        int codigo = vista.modificarNotta();
        for (int i = 0; i < contador; i++) {
            if (codigo == estudiantes[i].getCodigo()) {
                double notaM = vista.pedirNotaM();
                double notaS = vista.pedirNotaS();
                double notaH = vista.pedirNotaD();
                ModeloDesarrollo desarrollo = new ModeloDesarrollo(notaS, notaH);
                estudiantes[i].setMatematicas(notaM);
                estudiantes[i].setDesarrollo(desarrollo);
                return;
            }
            vista.mostrarMensaje("No se encontró un estudiante con ese código.");

        }

    }
}
