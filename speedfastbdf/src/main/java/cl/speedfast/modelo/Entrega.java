package cl.speedfast.modelo;

public class Entrega {

    private int id;
    private int pedidoId;
    private int repartidorId;
    private String estado;

    public Entrega(int pedidoId, int repartidorId, String estado) {
        this.pedidoId = pedidoId;
        this.repartidorId = repartidorId;
        this.estado = estado;
    }

    public int getPedidoId() { return pedidoId; }
    public int getRepartidorId() { return repartidorId; }
    public String getEstado() { return estado; }
}

