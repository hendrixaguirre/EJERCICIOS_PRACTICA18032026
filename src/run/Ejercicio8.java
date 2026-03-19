package run;

import javax.swing.*;

public class Ejercicio8 {
    public static void main(String[] args) {
        int num1;
        int num2;
        String msn = " ";
        num1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el primer número: "));
        num2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el segundo número: "));
        if (num1 > num2){
            msn += "El primer dígito ingresado es mayor, siendo el siguiente: " + num1;
        }else if(num1 < num2){
            msn += "El segundo dígito ingresado es mayor, siendo el siguiente: " + num2;
        }else {
            msn += "Los números ingresados son iguales";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
