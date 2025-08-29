import java.util.ArrayList;

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private Duenio duenio;
    private ArrayList<Consulta> consultas;

    public Mascota(String nombre, String especie, String raza, int edad, Duenio duenio) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.duenio = duenio;
        this.consultas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getRaza() { return raza; }
    public int getEdad() { return edad; }
    public Duenio getDuenio() { return duenio; }
    public ArrayList<Consulta> getConsultas() { return consultas; }

    public void agregarConsulta(Consulta c) {
        if (c != null) {
            consultas.add(c);
        }
    }
}