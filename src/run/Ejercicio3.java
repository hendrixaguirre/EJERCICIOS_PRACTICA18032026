package run;

import javax.swing.*;

public class Ejercicio3 {
    public static void main(String[] args) {
        int puntaje;
        String msn = " ";
        puntaje = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese su puntaje: "));

        if (puntaje >= 90 && puntaje <= 100){
            msn += "Su puntaje de " + puntaje + " es excelente";
        } else if (puntaje <= 89 && puntaje >=70) {
            msn += "Su puntaje de " + puntaje + " es bueno";
        }else if (puntaje <= 69 && puntaje >= 60){
            msn += "Su puntaje de " + puntaje + "es regular";
        }else if (puntaje < 60 && puntaje >= 0){
            msn += "Su puntaje de " + puntaje + " es deficiente";
        }else{
            msn += "Su puntaje de " + puntaje + " no es válido";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
