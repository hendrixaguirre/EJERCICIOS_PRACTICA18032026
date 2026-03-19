package run;

import javax.swing.*;

public class Ejercicio9 {
    public static void main(String[] args) {
        float total;
        float desc = 0.10f;
        String msn = " ";
        total = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el total de su compra: "));
        float descuento = total * desc;
        float desc_aplicado = total - descuento;

        if (total > 1000){
            msn += "Usted ha recibido un descuento del 10%, siendo su total a pagar de: " + desc_aplicado + " córdobas";
        }else{
            msn += "Su total no obtiene el 10% de descuento";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}
