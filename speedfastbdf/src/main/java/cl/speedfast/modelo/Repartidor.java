package cl.speedfast.modelo;

public class Repartidor {

    private int id;
    private String nombre;
    private String telefono;
    private String vehiculo;

    public Repartidor(String nombre, String telefono, String vehiculo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.vehiculo = vehiculo;
    }

    public Repartidor(int id, String nombre, String telefono, String vehiculo) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.vehiculo = vehiculo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getVehiculo() { return vehiculo; }
}

