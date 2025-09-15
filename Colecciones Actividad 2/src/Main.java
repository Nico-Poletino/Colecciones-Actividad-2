import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Alumno> listaAlumnos = new ArrayList<>();
        
        listaAlumnos.add(new Alumno("Juan Pérez", 8.5));
        listaAlumnos.add(new Alumno("María García", 9.2));
        listaAlumnos.add(new Alumno("Carlos López", 7.8));
        listaAlumnos.add(new Alumno("Ana Martínez", 8.9));
        listaAlumnos.add(new Alumno("Juan Pérez", 6.5));
        
        for (Alumno alumno : listaAlumnos) {
            System.out.println(alumno);
        }
    }
}