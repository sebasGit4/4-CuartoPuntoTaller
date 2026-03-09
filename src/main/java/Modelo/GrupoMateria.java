/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */


public class GrupoMateria {
    private int codGrupo;
    private String profesor;
    private double promGrupo;
    private int numEstudiantes;
    private int ganaron;

    public GrupoMateria() {
    }

    public GrupoMateria(int codGrupo, String profesor, double promGrupo, int numEstudiantes, int ganaron) {
        this.codGrupo = codGrupo;
        this.profesor = profesor;
        this.promGrupo = promGrupo;
        this.numEstudiantes = numEstudiantes;
        this.ganaron = ganaron;
    }

    public int getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(int codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    public double getPromGrupo() {
        return promGrupo;
    }

    public void setPromGrupo(double promGrupo) {
        this.promGrupo = promGrupo;
    }

    public int getNumEstudiantes() {
        return numEstudiantes;
    }

    public void setNumEstudiantes(int numEstudiantes) {
        this.numEstudiantes = numEstudiantes;
    }

    public int getGanaron() {
        return ganaron;
    }

    public void setGanaron(int ganaron) {
        this.ganaron = ganaron;
    }
    
    // 4. IMPRIMIR Datos del grupo elegido
    @Override
    public String toString() {
        return "GrupoMateria{" +
                "codGrupo=" + codGrupo +
                ", profesor=" + profesor +
                ", promGrupo=" + promGrupo +
                ", numEstudiantes=" + numEstudiantes +
                ", ganaron=" + ganaron + '}';
    }
    
    
    // Para comparar con mayorPromedioDeGrupo en Materia.java y devuelve un valor que ya existe
    public double calcularPromedio() {
        return this.promGrupo;
    }

    //3. Método calcular % de estudiantes que perdieron la materia
    public double porcentajeQuePerdio() {
        if (this.numEstudiantes == 0) {
            return 0.0;
        }
        double perdieron = this.numEstudiantes - this.ganaron;
        return (perdieron / this.numEstudiantes) * 100;
    }
}
