package ni.edu.uam.modelo;

import javax.swing.JOptionPane;

public class Cocina {
    // Aquí es donde está el cambio: el método ahora recibe (Pedido, Cajero, Cliente)
    public void prepararPedido(Pedido pedido, Cajero cajero, Cliente cliente) {

        pedido.cambiarEstado("En preparación");
        JOptionPane.showMessageDialog(null, "Cocina: El pedido de " + cliente.getNombre() + " está en preparación.");

        pedido.cambiarEstado("Listo");
        JOptionPane.showMessageDialog(null, "Cocina: Pedido finalizado.");

        // La cocina le avisa al cajero y le pasa el cliente para que sepa a quién llamar
        cajero.notificarPedidoListo(cliente);
    }
}