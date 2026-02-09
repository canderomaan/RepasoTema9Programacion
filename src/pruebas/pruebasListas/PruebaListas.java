package pruebas.pruebasListas;

import listas.Ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class PruebaListas {
    public static void main(String[] args) {
        List<Ejercicio1> listaClase = new ArrayList<>();

        //Añadimos los 6 compañeros
        listaClase.add(new Ejercicio1("Candela"));
        listaClase.add(new Ejercicio1("Miguel"));
        listaClase.add(new Ejercicio1("Alejandro"));
        listaClase.add(new Ejercicio1("Sergio"));
        listaClase.add(new Ejercicio1("Carla"));
        listaClase.add(new Ejercicio1("Ángel"));

        //Mostrar nombre por pantalla
        System.out.println("--Lista nombre de compañeros--");
        for (Ejercicio1 ejercicio1 : listaClase) {
            System.out.println("Nombre: " + ejercicio1.getNombre());
        }
    }
}
