/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */


public class Materia {
    private String codMat;
    private String nomMat;
    private int numGrupos;
    private GrupoMateria[] grupos;
    private int indice;

    public Materia() {
    }

    public Materia(String codMat, String nomMat, int numGrupos) {
        this.codMat = codMat;
        this.nomMat = nomMat;
        this.numGrupos = numGrupos;
        this.grupos = new GrupoMateria[numGrupos];
        this.indice = 0;
    }

    public void agregarGrupo(GrupoMateria grupo) {
        if (this.indice < this.numGrupos) {
            this.grupos[this.indice] = grupo;
            this.indice++;
        } else {
            System.out.println("El arreglo de grupos esta lleno");
        }
    }

    public String getCodMat() {
        return codMat;
    }

    public void setCodMat(String codMat) {
        this.codMat = codMat;
    }

    public String getNomMat() {
        return nomMat;
    }

    public void setNomMat(String nomMat) {
        this.nomMat = nomMat;
    }

    public int getNumGrupos() {
        return numGrupos;
    }

    public void setNumGrupos(int numGrupos) {
        this.numGrupos = numGrupos;
    }
    
    //OPCION 2
    @Override
    public String toString() {
        return "Materia{" +
                "codMat=" + codMat +
                ", nomMat=" + nomMat +
                ", numGrupos=" + numGrupos +
                ", indice=" + indice + '}';
    }
    
    //3. Buscar grupo
    
    public String buscarGrupo(int codGrupo) {
        if (this.grupos != null) {
            for (int i = 0; i < this.indice; i++) {
                if (this.grupos[i] != null) {
                    if (this.grupos[i].getCodGrupo() == codGrupo) {
                        return this.grupos[i].toString();
                    }
                }
            }
        }
        return "No existe un grupo con este codigo de grupo";
    }
    
        //3. porcentaje que perdio
    public String porcentajeQuePerdioGrupo(int codGrupo) {
    for (int i = 0; i < this.indice; i++) {
        if (this.grupos[i] != null && this.grupos[i].getCodGrupo() == codGrupo) {
            double porcentaje = this.grupos[i].porcentajeQuePerdio();
            return "Porcentaje que perdio el grupo " + codGrupo + ": " + porcentaje + "%";
        }
    }
    return "No existe un grupo con este codigo de grupo";
}
    
    // 5. calcular mayor promedio
    public double mayorPromedioDeGrupo() {
        double mayorPromedio = 0.0;

        if (this.grupos != null && this.indice > 0) {
            mayorPromedio = this.grupos[0].calcularPromedio();  

            for (int i = 1; i < this.indice; i++) {
                if (this.grupos[i] != null) {
                    double promedioActual = this.grupos[i].calcularPromedio();
                    if (promedioActual > mayorPromedio) {
                        mayorPromedio = promedioActual;
                    }
                }
            }
        }

        return mayorPromedio;
    }

    // 6. Cambiar el profesor
    public void modificarProfesor(int codGrupo, String otroProfesor) {
        if (this.grupos != null) {
            for (int i = 0; i < this.indice; i++) {
                if (this.grupos[i] != null) {
                    if (this.grupos[i].getCodGrupo() == codGrupo) {
                        this.grupos[i].setProfesor(otroProfesor);
                        System.out.println("Profesor modificado exitosamente");
                        return;
                    }
                }
            }
        }
        System.out.println("No se encontro el grupo con codigo: " + codGrupo);
    }
}


