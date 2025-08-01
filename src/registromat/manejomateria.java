/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package registromat;

import javax.swing.JOptionPane;

/**
 *
 * @author KAROL TORRES
 */
public class manejomateria {
public static void main(String[] args) {
        registromat.universidad miLibreria = new registromat.universidad();

        while (true) {
            String menu = "Menú:\n" +
                    "1. Agregar Materia\n" +
                    "2. Mostrar el catálogo de materias\n" +
                    "3. Limpiar\n"+
                    "4. Buscar materia\n"+
                    "5. Salir";
            String opcion = JOptionPane.showInputDialog(menu);

            switch (opcion) {
                case "1":
                    String asignatura = JOptionPane.showInputDialog("Ingrese la asignatura:");
                    String profesor = JOptionPane.showInputDialog("Ingrese el nombre del profesor:");
                    int numcreditos= Integer.parseInt(JOptionPane.showInputDialog("Ingrese numeros de credito para materia:"));
                    String horario = JOptionPane.showInputDialog("Ingrese el horario diurno o nocturno:");
                    int precio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el precio a pagar:"));

                    registromat.materia nuevamateria;
                    nuevamateria = new registromat.materia(asignatura, profesor, numcreditos, horario, precio);
                    miLibreria.agregarmateria(nuevamateria);
                    
                    JOptionPane.showMessageDialog(null, "La materia  se ha agregado al catálogo.");
                    break;

                case "2":
                    miLibreria.mostrarCatalogo();
                    break;

                case "3":
                    miLibreria.limpiarmateria();
                    break;
                 
                case "4":
                    miLibreria.mostrarmateria();
                    break;
                    
                case "5":
                    JOptionPane.showMessageDialog(null, "¡Hasta luego!");
                    System.exit(0);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Por favor, elija una opción válida.");
                    break;
            }
        }
    }
}
