
package com.mycompany.practicaarquitectura.modelo;

public class Validacion {
    private Validacion(){   
    }
    
    public static boolean validar(String cedula) throws CedException {
 
        if (cedula == null || cedula.isEmpty()) {
            throw new CedException("La cédula no puede estar vacía");
        }
 
        //Solo se permiten números
        if (!cedula.matches("\\d+")) {
            throw new CedException("Solo se permiten números");
        }
 
        // 2) Debe tener exactamente 10 dígitos
        if (cedula.length() != 10) {
            throw new CedException("La cédula debe tener exactamente 10 dígitos.");
        }
 
        // 3) Código de provincia válido (01-24)
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (provincia < 1 || provincia > 24) {
            throw new CedException("El código de provincia no es válido.");
        }
 
        // 4) Tercer dígito debe ser menor a 6 (persona natural)
        int tercerDigito = Character.getNumericValue(cedula.charAt(2));
        if (tercerDigito >= 6) {
            throw new CedException("El tercer dígito no corresponde a una cédula de persona natural.");
        }
 
        // 5) Algoritmo módulo 10
        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;
 
        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(cedula.charAt(i)) * coeficientes[i];
            if (digito > 9) {
                digito -= 9;
            }
            suma += digito;
        }
 
        int digitoVerificador = Character.getNumericValue(cedula.charAt(9));
        int residuo = suma % 10;
        int resultado = (residuo == 0) ? 0 : 10 - residuo;
 
        if (resultado != digitoVerificador) {
            throw new CedException("La cédula ingresada no es válida");
        }
 
        return true;
    }
}
