import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controller c = new Controller(new ClinicaVeterinaria());

        int op = -1;
        while (op != 0) {
            System.out.println("\n1) Dueño  2) Mascota  3) Consulta");
            System.out.println("4) Esp. más atendida  5) Mascota más consultas");
            System.out.println("6) Promedio consultas/mes  7) Listar  0) Salir");
            op = Integer.parseInt(sc.nextLine());

            if (op == 1) {
                System.out.print("Nombre dueño: "); String n = sc.nextLine();
                System.out.print("Teléfono: "); int t = Integer.parseInt(sc.nextLine());
                System.out.print("Correo: "); String co = sc.nextLine();
                c.crearDuenio(n,t,co);

            } else if (op == 2) {
                System.out.print("Nombre dueño: "); String nd = sc.nextLine();
                Duenio d = null;
                for (Duenio du : c.getClinica().getDuenios()) 
                    if (du.getNombre().equalsIgnoreCase(nd)) d = du;
                if (d!=null) {
                    System.out.print("Nombre mascota: "); String nm = sc.nextLine();
                    System.out.print("Especie: "); String e = sc.nextLine();
                    System.out.print("Raza: "); String r = sc.nextLine();
                    System.out.print("Edad: "); int ed = Integer.parseInt(sc.nextLine());
                    c.crearMascota(nm,e,r,ed,d);
                }

            } else if (op == 3) {
                System.out.print("Nombre mascota: "); String nm = sc.nextLine();
                Mascota m = null;
                for (Mascota ma : c.getClinica().getMascotas()) 
                    if (ma.getNombre().equalsIgnoreCase(nm)) m = ma;
                if (m!=null) {
                    System.out.print("Fecha (YYYY-MM): "); String f = sc.nextLine();
                    System.out.print("Motivo: "); String mot = sc.nextLine();
                    System.out.print("Tratamiento: "); String tr = sc.nextLine();
                    c.crearConsulta(f,mot,tr,m);
                }

            } else if (op == 4) {
                System.out.println("Especie más atendida: " + c.especieMasAtendida());
            } else if (op == 5) {
                System.out.println("Mascota con más consultas: " + c.mascotaConMasConsultas());
            } else if (op == 6) {
                System.out.println("Promedio consultas/mes: " + c.promedioConsultasPorMes());
            } else if (op == 7) {
                for (Duenio d : c.getClinica().getDuenios()) {
                    System.out.println(d.getNombre());
                    for (Mascota m : d.getMascotas()) {
                        System.out.println("   - " + m.getNombre() + " (" + m.getConsultas().size() + " consultas)");
                    }
                }
            }
        }
        sc.close();
    }
}