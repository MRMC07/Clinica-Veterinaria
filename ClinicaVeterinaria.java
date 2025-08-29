import java.util.ArrayList;

public class ClinicaVeterinaria {
    private ArrayList<Duenio> duenios;
    private ArrayList<Mascota> mascotas;
    private ArrayList<Consulta> consultas;

    public ClinicaVeterinaria() {
        duenios = new ArrayList<>();
        mascotas = new ArrayList<>();
        consultas = new ArrayList<>();
    }

    public ArrayList<Duenio> getDuenios() { return duenios; }
    public ArrayList<Mascota> getMascotas() { return mascotas; }
    public ArrayList<Consulta> getConsultas() { return consultas; }

    public void agregarDuenio(Duenio d) {
        if (d != null) {
            duenios.add(d);
        }
    }

    public void agregarMascota(Mascota m) {
        if (m != null) {
            mascotas.add(m);
        }
    }

    public void agregarConsulta(Consulta c) {
        if (c != null) {
            consultas.add(c);
        }
    }
}