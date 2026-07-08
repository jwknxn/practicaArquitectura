
package com.mycompany.practicaarquitectura.modelo;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        //objeto pais
        
        Pais p=new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");
        
        //objeto de direccion
      
        
        //objeto estudiante
        Estudiante e=new Estudiante();
        e.setNombre(JOptionPane.showInputDialog("ingrese su nombre : "));
        e.setApellido(JOptionPane.showInputDialog("ingrese su apellido : "));
        //pedir cedula hasta q sea correcta
        boolean cedulaValida = false;
        while (!cedulaValida) {
            String cedula = JOptionPane.showInputDialog("ingrese su cedula : ");
            try {
                e.setCedula(cedula);
                cedulaValida = true;
            } catch (CedException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Cédula inválida", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        //objeto direccion
        Direccion dir = new Direccion();
        dir.setCalle(JOptionPane.showInputDialog("ingrese su calle : "));
        dir.setCiudad(JOptionPane.showInputDialog("ingrese su ciudad : "));
        dir.setCodPostal(Integer.parseInt(JOptionPane.showInputDialog("ingrese su codigo postal : ")));
        dir.setPais(p);
        e.setDireccion(dir);
        System.out.println(e.toString());
        JOptionPane.showMessageDialog(null, e.toString());
        
    }
}
