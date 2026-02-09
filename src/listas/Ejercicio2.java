package listas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio2 {
    //Atributos
    //Declaro la lista de numeros enteros
    List<Integer> numeros;

    //Constructor
    public Ejercicio2() {
        this.numeros = new ArrayList<>();
    }

    //Getters y setters

    //Métodos
    public void generarNumRandom(){
        int tamanyo, numAlAzar;//Tamaño aleatorio entre 10 y 20
        tamanyo = (int)(Math.random()*(20-10+1)+10); //Hacemos la formula

        for (int i = 0; i < tamanyo; i++) {
            numAlAzar = (int) (Math.random() * 101);//Se multiplica por 101 porque el limite superior es exclusivo

            //Añadimos a la lista
            numeros.add(numAlAzar);
        }
    }

    @Override
    public String toString() {
        int suma = 0, max, min;//Variable para acumular la suma total

        for (Integer numero : numeros)
            suma += numero;//Suma valor de numero a lo que teniamos en suma

        //Calculamos el promedio.
        double media = (double) suma / numeros.size();

        //Se utiliza el 'Collections' para utilizar max y min de numeros
        max = Collections.max(numeros);
        min = Collections.min(numeros);

        //imprimimos la cadena
        return "--- RESULTADOS ESTADÍSTICOS ---\n"+
                "Lista: "+numeros+"\n"+
                "Tamaño: "+numeros.size() + "\n"+
                "Suma: "+suma+"\n"+
                "Media: "+String.format("%.2f",media)+"\n"+
                "Máximo: "+max+"\n"+
                "Mínimo: "+min;
    }
}
