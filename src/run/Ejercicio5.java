package run;

import javax.swing.*;

public class Ejercicio5 {
    public static void main(String[] args) {
        float sueldo;
        String msn = " ";
        sueldo = Float.parseFloat(JOptionPane.showInputDialog(null, "Digite su sueldo en córdobas: "));

        if (sueldo < 8000){
            msn += "Debido a que su sueldo corresponde a la cantidad de " + sueldo + " córdobas, ha \n obtenido un bono de 500 córdobas. Por lo que, su sueldo actual es de: " + (sueldo + 500);
        }else{
            msn += "Debido a que su sueldo corresponde a la cantidad \n de " + sueldo + " córdobas, no obtiene el bono";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
