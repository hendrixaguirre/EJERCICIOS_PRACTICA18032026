package run;

import javax.swing.*;

public class Ejercicio10 {
    public static void main(String[] args) {
        int num;
        String msn = " ";
        num = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un número: "));

        if (num > 0){
            msn += "El número ingresado es positivo";
        } else if (num < 0) {
            msn += "El número ingresado es negativo";
        } else {
            msn += "El número ingresado es cero";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
