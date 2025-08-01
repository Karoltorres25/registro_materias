/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package registromat;

/**
 *
 * @author KAROL TORRES
 */
public class materia {
  private  String asignatura;
  private String profesor;
  private int numcreditos;
  private String horario;
  private int precio;

    public materia(String asignatura, String profesor, int numcreditos, String horario, int precio) {
        this.asignatura = asignatura;
        this.profesor = profesor;
        this.numcreditos = numcreditos;
        this.horario = horario;
        this.precio = precio;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    public int getNumcreditos() {
        return numcreditos;
    }

    public void setNumcreditos(int numcreditos) {
        this.numcreditos = numcreditos;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "materia{" + "asignatura=" + asignatura + ", profesor=" + profesor + ", numcreditos=" + numcreditos + ", horario=" + horario + ", precio=" + precio + '}';
    }
  
    
}
