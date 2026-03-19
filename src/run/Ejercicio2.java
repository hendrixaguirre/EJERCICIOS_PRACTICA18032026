package run;

import javax.swing.*;

public class Ejercicio2 {
    public static void main(String[] args) {
        String pw = "123456789";
        String ur = "duran";
        String usuario;
        String contraseña;

        usuario = JOptionPane.showInputDialog(null, "Ingrese su usuario: ");
        contraseña = JOptionPane.showInputDialog(null, "Ingrese su contraseña");


        if (usuario.equals(ur) && contraseña.equals(pw)){
            JOptionPane.showMessageDialog(null, "Acceso permitido");
        }else {
            JOptionPane.showMessageDialog(null, "Acceso denegado");
            return;
        }
    }
}
