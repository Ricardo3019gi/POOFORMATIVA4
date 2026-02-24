package cl.speedfast.modelo;

public class Pedido {

    private int id;
    private String cliente;
    private String direccion;
    private String tipo;
    private String estado;

    public Pedido(String cliente, String direccion, String tipo, String estado) {
        this.cliente = cliente;
        this.direccion = direccion;
        this.tipo = tipo;
        this.estado = estado;
    }

    public Pedido(int id, String cliente, String direccion, String tipo, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.direccion = direccion;
        this.tipo = tipo;
        this.estado = estado;
    }

    // Getters
    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public String getDireccion() { return direccion; }
    public String getTipo() { return tipo; }
    public String getEstado() { return estado; }
}
