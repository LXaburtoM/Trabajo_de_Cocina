package ni.edu.uam.modelo;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<Producto> productos;
    private String estado;

    public Pedido() {
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
    }

    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    public void cambiarEstado(String e) {
        this.estado = e;
    }

    public String getEstado() { return estado; }
}



