import java.util.ArrayList;

public class Duenio {
    private String nombre;
    private int telefono;
    private String correo;
    private ArrayList<Mascota> mascotas;

    public Duenio(String nombre, int telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.mascotas = new ArrayList<>();
    }

    
    public String getNombre() { return nombre; }
    public int getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public ArrayList<Mascota> getMascotas() { return mascotas; }

    
    public void agregarMascota(Mascota m) {
        if (m != null) {
            mascotas.add(m);
        }
    }
}