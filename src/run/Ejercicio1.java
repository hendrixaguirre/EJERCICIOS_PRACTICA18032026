package run;

import javax.swing.*;

public class Ejercicio1 {
    public static void main(String[] args) {
        int num;
        num = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un número: "));
        String msn = " ";

        if (num % 2 == 0){
            msn += "El número es par";
        }
        else {
            msn += "El número es impar";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
