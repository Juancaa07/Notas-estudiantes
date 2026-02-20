import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {





        Estudiante e1 = new Estudiante("Sofia", 3.5, 3.9, 4.5);
        e1.mostrarInformacion();

        System.out.println("El promedio es:" + e1.calcularPromedio());

        System.out.println(e1.estaAprovado(3.0));
        Estudiante e2 = new Estudiante("lAURA");
        e2.asignarNotas(4.5 , 2.9, 1.5);

        e2.mostrarInformacion();

        System.out.println("El promedio es:" + e2.calcularPromedio());

        System.out.println(e2.estaAprovado(3.0));





    }
}