import java.util.ArrayList;
import java.util.HashMap;

public class Controller {
    private ClinicaVeterinaria clinica;

    public Controller(ClinicaVeterinaria clinica) {
        this.clinica = clinica;
    }

    public Duenio crearDuenio(String nombre, int telefono, String correo) {
        Duenio d = new Duenio(nombre, telefono, correo);
        clinica.getDuenios().add(d);
        return d;
    }

    public Mascota crearMascota(String nombre, String especie, String raza, int edad, Duenio duenio) {
        Mascota m = new Mascota(nombre, especie, raza, edad, duenio);
        clinica.getMascotas().add(m);
        duenio.agregarMascota(m);
        return m;
    }

    public Consulta crearConsulta(String fecha, String motivo, String tratamiento, Mascota mascota) {
        Consulta c = new Consulta(fecha, motivo, tratamiento, mascota);
        clinica.getConsultas().add(c);
        mascota.agregarConsulta(c);
        return c;
    }

    // Reportes más simples
    public String especieMasAtendida() {
        HashMap<String,Integer> cont = new HashMap<>();
        for (Consulta c : clinica.getConsultas()) {
            String e = c.getMascota().getEspecie();
            cont.put(e, cont.getOrDefault(e, 0) + 1);
        }
        String maxEsp = "N/A"; int max = 0;
        for (String e : cont.keySet()) {
            if (cont.get(e) > max) { max = cont.get(e); maxEsp = e; }
        }
        return maxEsp;
    }

    public String mascotaConMasConsultas() {
        String nombre = "N/A"; int max = 0;
        for (Mascota m : clinica.getMascotas()) {
            if (m.getConsultas().size() > max) {
                max = m.getConsultas().size();
                nombre = m.getNombre();
            }
        }
        return nombre;
    }

    public double promedioConsultasPorMes() {
        HashMap<String,Integer> porMes = new HashMap<>();
        for (Consulta c : clinica.getConsultas()) {
            String mes = c.getFecha().substring(0,7);
            porMes.put(mes, porMes.getOrDefault(mes,0)+1);
        }
        if (porMes.isEmpty()) return 0;
        return (double)clinica.getConsultas().size() / porMes.size();
    }

    public ClinicaVeterinaria getClinica() { return clinica; }
}