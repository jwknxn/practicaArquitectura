
package com.mycompany.practicaarquitectura.modelo;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        //objeto pais
        
        Pais p=new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");
        
        //objeto estudiante
        Estudiante e=new Estudiante();
        e.setNombre(JOptionPane.showInputDialog("Ingrese su nombre : "));
        e.setApellido(JOptionPane.showInputDialog("Ingrese su apellido : "));
        //pedir cedula hasta q sea correcta
        boolean cedulaValida = false;
        while (!cedulaValida) {
            String cedula = JOptionPane.showInputDialog("Ingrese su cedula : ");
            try {
                e.setCedula(cedula);
                cedulaValida = true;
            } catch (CedException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        
        //objeto direccion
        Direccion dir = new Direccion();
        dir.setCalle(JOptionPane.showInputDialog("Ingrese su calle : "));
        dir.setCiudad(JOptionPane.showInputDialog("Ingrese su ciudad : "));
        dir.setCodPostal(Integer.parseInt(JOptionPane.showInputDialog("Ingrese su codigo postal : ")));
        dir.setPais(p);
        e.setDireccion(dir);
        System.out.println(e.toString());
        JOptionPane.showMessageDialog(null, e.toString());
        
    }
}
