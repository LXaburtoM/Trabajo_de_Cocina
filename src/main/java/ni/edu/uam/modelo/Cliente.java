package ni.edu.uam.modelo;

public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    public void hacerPedido(Cajero cajero, Cocina cocina) {
        cajero.mostrarMenuYRecibirPedido(this, cocina);
    }
}
