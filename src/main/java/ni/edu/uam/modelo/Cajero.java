package ni.edu.uam.modelo;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Cajero {
    private String nombre;
    private List<Producto> menu;

    public Cajero(String nombre) {
        this.nombre = nombre;
        this.menu = new ArrayList<>();
        menu.add(new Producto("Café Americano", 2.50));
        menu.add(new Producto("Muffin", 3.00));
        menu.add(new Producto("Sándwich", 4.50));
        menu.add(new Producto("Té Verde", 2.00));
        menu.add(new Producto("Galleta", 1.50));
    }

    public void mostrarMenuYRecibirPedido(Cliente cliente, Cocina cocina) {
        String textoMenu = "=== Menú Cafetería ===\nSeleccione una opción:\n";
        for (int i = 0; i < menu.size(); i++) {
            textoMenu += (i + 1) + ". " + menu.get(i).getNombre() + " ($" + menu.get(i).getPrecio() + ")\n";
        }
        textoMenu += (menu.size() + 1) + ". Salir\n\nElija una opción:";

        String entrada = JOptionPane.showInputDialog(null, textoMenu, "Realizar Pedido", JOptionPane.QUESTION_MESSAGE);

        if (entrada != null && !entrada.isEmpty()) {
            // AQUÍ INICIA EL TRY-CATCH
            try {
                int opcion = Integer.parseInt(entrada); // Intenta convertir el texto a número

                if (opcion > 0 && opcion <= menu.size()) {
                    Pedido nuevoPedido = crearPedido(menu.get(opcion - 1));
                    enviarACocina(nuevoPedido, cocina, cliente);
                } else if (opcion == menu.size() + 1) {
                    JOptionPane.showMessageDialog(null, "Saliendo del menú. ¡Vuelva pronto!");
                } else {
                    JOptionPane.showMessageDialog(null, "Error: Opción fuera de rango. Intente nuevamente.", "Error", JOptionPane.WARNING_MESSAGE);
                }

            } catch (NumberFormatException e) {
                // Si el usuario escribe letras o símbolos, el programa "atrapa" el error aquí
                JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número válido.", "Entrada Inválida", JOptionPane.ERROR_MESSAGE);
            }
            // FIN DEL TRY-CATCH
        }
    }

    private Pedido crearPedido(Producto p) {
        Pedido pedido = new Pedido();
        pedido.agregarProducto(p);
        JOptionPane.showMessageDialog(null, "Cajero " + nombre + ": Registrando " + p.getNombre() + "...");
        return pedido;
    }

    private void enviarACocina(Pedido pedido, Cocina cocina, Cliente cliente) {
        cocina.prepararPedido(pedido, this, cliente);
    }

    public void notificarPedidoListo(Cliente cliente) {
        notificarCliente(cliente);
    }

    public void notificarCliente(Cliente cliente) {
        JOptionPane.showMessageDialog(null, "Cajero " + nombre + ": ¡" + cliente.getNombre() + ", su pedido está listo!");
    }
}