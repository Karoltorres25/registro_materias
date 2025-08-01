/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package registromat;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class universidad {
    
    private List<materia> catalogo;
    
    public universidad() {
        catalogo = new ArrayList<>();
    }
  public void agregarmateria(materia materia1) {
        catalogo.add(materia1); 
    } 
  public void limpiarmateria() {
        catalogo.clear(); 
        JOptionPane.showMessageDialog(null, "limpiado.");
    }
  public void mostrarmateria() {
        
        if (catalogo.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No hay materias registradas para buscar.");
        return;
    }

    String nombreBuscar = JOptionPane.showInputDialog("Ingresa el nombre de la materia a buscar:");
    boolean encontrada = false;

    for (materia m : catalogo) {
        if (m.getAsignatura().equalsIgnoreCase(nombreBuscar)) {
            JOptionPane.showMessageDialog(null, "Materia encontrada:\n" + m.toString());
            encontrada = true;
            break;
        }
    }

    }
  
  
  public void mostrarCatalogo() {
        if (catalogo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La librería está vacía.");
        } else {
            StringBuilder catalogoTexto = new StringBuilder("Catálogo de la librería:\n");
            for (materia materia1 : catalogo) {
                catalogoTexto.append(materia1).append("\n");
            }
            JOptionPane.showMessageDialog(null, catalogoTexto.toString());
        }
    }
}
