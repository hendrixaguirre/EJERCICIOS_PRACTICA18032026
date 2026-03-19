package run;

import javax.swing.*;

public class Ejercicio4 {
    public static void main(String[] args) {
        int anio;
        String msn = " ";
        anio = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un año: "));

        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
            msn += "El año " + anio + " es bisiesto";
        } else {
            msn += "El año " + anio + " no es bisiesto";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
