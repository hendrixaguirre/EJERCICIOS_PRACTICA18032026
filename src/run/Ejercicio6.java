package run;

import javax.swing.*;

public class Ejercicio6 {
    public static void main(String[] args) {
        int cali1;
        int cali2;
        int cali3;
        float prom;
        String msn = " ";
        cali1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la primera calificación: "));
        cali2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la segunda calificación: "));
        cali3 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la tercera calificación: "));
        prom = (float)(cali1 + cali2 + cali3)/3;

        if (prom >= 70 && prom <= 100){
            msn += "Ha aprobado el semestre, con un promedio de: " + prom;
        } else if (prom < 70 && prom >= 0) {
            msn += "Ha reprobado el semestre, con un promedio de: " + prom;
        }else{
            msn += "Ingrese calificaciones válidas";
        }

        JOptionPane.showMessageDialog(null, msn);

    }
}
