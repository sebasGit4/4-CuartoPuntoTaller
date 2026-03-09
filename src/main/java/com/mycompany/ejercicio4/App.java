/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio4;

/**
 *
 * @author sebas
 */

import Modelo.GrupoMateria;
import Modelo.Materia;
import Vista.Vista;

public class App {

    private static Materia materia;
    private static Vista vista = new Vista();

    public static void main(String[] args) {
        int opcion;

        do {
            opcion = vista.mostrarMenuPrincipal();

            switch (opcion) {
                case 1:
                    crearMateria();
                    break;
                case 2:
                    reporteCompleto();
                    break;
                case 3:
                    porcentajePerdio();
                    break;
                case 4:
                    buscarGrupo();
                    break;
                case 5:
                    mayorPromedio();
                    break;
                case 6:
                    modificarProfesor();
                    break;
                case 0:
                    vista.mostrarMensaje("Saliendo.");
                    break;
                default:
                    vista.mostrarMensaje("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    // Crear materia y todos sus grupos
    private static void crearMateria() {
        String cod  = vista.pedirCodigoMateria();
        String nom  = vista.pedirNombreMateria();
        int numGrup = vista.pedirNumeroGrupos();

        materia = new Materia(cod, nom, numGrup);

        for (int i = 1; i <= numGrup; i++) {
            vista.mostrarEncabezadoGrupo(i, numGrup);

            int    codGrupo      = vista.pedirCodigoGrupo();
            String profesor      = vista.pedirNombreProfesor();
            double promedio      = vista.pedirPromedioGrupo();
            int    numEst        = vista.pedirNumeroEstudiantes();
            int    ganaron       = vista.pedirNumeroGanaron(numEst);

            GrupoMateria grupo = new GrupoMateria(codGrupo, profesor, promedio, numEst, ganaron);
            materia.agregarGrupo(grupo);

            vista.mostrarConfirmacionGrupo(codGrupo);
        }

        vista.mostrarMensaje("Materia creada exitosamente con todos sus grupos.");
    }

    //  2.Reporte completo
    private static void reporteCompleto() {
        if (materia == null) {
            vista.mostrarMensaje("Primero debe crear la materia (opcion 1).");
            return;
        }
        vista.mostrarMensaje(materia.toString());
    }

    // 3.Porcentaje que perdio en X grupo
    private static void porcentajePerdio() {
        if (materia == null) {
            vista.mostrarMensaje("Primero debe crear la materia (opcion 1).");
            return;
        }
        int cod = vista.pedirCodigoGrupoPorcentaje();
        String resultado = materia.buscarGrupo(cod);

        if (resultado.equals("No existe un grupo con este codigo de grupo")) {
            vista.mostrarMensaje(resultado);
        } else {
            // Buscar el grupo para calcular el porcentaje
            String porcentaje = materia.porcentajeQuePerdioGrupo(cod);
            vista.mostrarMensaje(porcentaje);
        }
    }

    // Buscar grupo por codigo
    private static void buscarGrupo() {
        if (materia == null) {
            vista.mostrarMensaje("Primero debe crear la materia (opcion 1).");
            return;
        }
        int cod = vista.pedirCodigoGrupoBuscar();
        vista.mostrarMensaje(materia.buscarGrupo(cod));
    }

    // 5. Mayor promedio de grupo
    private static void mayorPromedio() {
        if (materia == null) {
            vista.mostrarMensaje("Primero debe crear la materia (opcion 1).");
            return;
        }
        double mayor = materia.mayorPromedioDeGrupo();
        vista.mostrarMensaje("El mayor promedio de grupo es: " + mayor);
    }

    // Modificar profesor
    private static void modificarProfesor() {
        if (materia == null) {
            vista.mostrarMensaje("Primero debe crear la materia (opcion 1).");
            return;
        }
        int    cod          = vista.pedirCodigoGrupoModificar();
        String nuevoProfe   = vista.pedirNuevoProfesor();
        materia.modificarProfesor(cod, nuevoProfe);
    }
}
