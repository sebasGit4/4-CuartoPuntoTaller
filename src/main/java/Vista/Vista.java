/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author sebas
 */

import java.util.Scanner;

public class Vista {
    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    // Menu

    public int mostrarMenuPrincipal() {
        System.out.println("========== MENU PRINCIPAL ==========");
        System.out.println("1. Crear materia y registrar grupos");
        System.out.println("2. Ver reporte completo de la materia");
        System.out.println("3. Ver porcentaje que perdio un grupo");
        System.out.println("4. Buscar grupo por codigo");
        System.out.println("5. Obtener mayor promedio de grupo");
        System.out.println("6. Modificar profesor de un grupo");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
        return scanner.nextInt();
    }

    // Datos materia

    public String pedirCodigoMateria() {
        System.out.print("Ingrese el codigo de la materia (3-5 caracteres): ");
        return scanner.next();
    }

    public String pedirNombreMateria() {
        System.out.print("Ingrese el nombre de la materia: ");
        scanner.nextLine(); 
        return scanner.nextLine();
    }

    public int pedirNumeroGrupos() {
        System.out.print("Ingrese el numero de grupos (1-12): ");
        return scanner.nextInt();
    }

    // Datos Grupo

    public void mostrarEncabezadoGrupo(int numero, int total) {
        System.out.println("==========================================");
        System.out.println("Registrando Grupo " + numero + " de " + total);
        System.out.println("==========================================");
    }

    public int pedirCodigoGrupo() {
        System.out.print("Ingrese el codigo del grupo (1-60): ");
        return scanner.nextInt();
    }

    public String pedirNombreProfesor() {
        System.out.print("Ingrese el nombre del profesor: ");
        scanner.nextLine(); 
        return scanner.nextLine();
    }

    public double pedirPromedioGrupo() {
        System.out.print("Ingrese el promedio del grupo (0 - 5.0): ");
        return scanner.nextDouble();
    }

    public int pedirNumeroEstudiantes() {
        System.out.print("Ingrese el numero FINAL de estudiantes (0-25): ");
        return scanner.nextInt();
    }

    public int pedirNumeroGanaron(int numEstudiantes) {
        System.out.print("Ingrese el numero de estudiantes que ganaron (0-" + numEstudiantes + "): ");
        return scanner.nextInt();
    }

    public void mostrarConfirmacionGrupo(int codigo) {
        System.out.println("Grupo "+ codigo +" registrado exitosamente.");
        System.out.println("============================================");
    }

    // Operaciones

    public int pedirCodigoGrupoBuscar() {
        System.out.print("Ingrese el codigo del grupo a buscar: ");
        return scanner.nextInt();
    }

    public int pedirCodigoGrupoModificar() {
        System.out.print("Ingrese el codigo del grupo a modificar: ");
        return scanner.nextInt();
    }

    public String pedirNuevoProfesor() {
        System.out.print("Ingrese el nuevo nombre del profesor: ");
        scanner.nextLine(); 
        return scanner.nextLine();
    }

    public int pedirCodigoGrupoPorcentaje() {
        System.out.print("Ingrese el codigo del grupo para calcular porcentaje: ");
        return scanner.nextInt();
    }

    // Mostrar mensaje de resultado

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}

