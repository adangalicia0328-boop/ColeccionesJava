import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Alumno> listaAlumnos= new ArrayList<>();
        Alumno alumno1= new Alumno("Juan",6);
        Alumno alumno2= new Alumno("Maria",3);
        Alumno alumno3= new Alumno("Jose",4);
        listaAlumnos.add(alumno1);
        listaAlumnos.add(alumno2);
        listaAlumnos.add(alumno3);
        System.out.println(listaAlumnos);

        System.out.println("nombre en el indice 2" + listaAlumnos.get(2).getNombre());


    }
}