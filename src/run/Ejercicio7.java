package run;

import javax.swing.*;

public class Ejercicio7 {
    public static void main(String[] args) {
        int edad;
        String msn = " ";
        edad = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese su edad: "));

        if (edad >= 18 && edad < 100){
            msn += "Es mayor de edad";
        } else if (edad < 18 && edad > 0) {
            msn += "Es menor de edad";
        }else{
             msn += "Ingrese una edad válida!";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
