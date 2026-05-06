package ni.edu.uam.main;

// Importaciones necesarias de tu paquete modelo
import ni.edu.uam.modelo.Cajero;
import ni.edu.uam.modelo.Cliente;
import ni.edu.uam.modelo.Cocina;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Cajero cajeroPrincipal = new Cajero("Daniel");
        Cocina cocinaPrincipal = new Cocina();

        String nombreIn = JOptionPane.showInputDialog(
                null,
                "Bienvenido al Sistema de Cafetería\nIngrese su nombre para registrarse:",
                "Registro",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (nombreIn != null && !nombreIn.isEmpty()) {
            Cliente clienteNuevo = new Cliente(nombreIn);
            clienteNuevo.hacerPedido(cajeroPrincipal, cocinaPrincipal);
        } else {
            JOptionPane.showMessageDialog(null, "Registro cancelado.");
        }
    }
}