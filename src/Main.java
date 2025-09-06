import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {

        //Desafio 17
        /*
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa los nombres deseados, separados por coma: ");
        String nombres = sc.nextLine();
        ArrayList<String> listaNombres = new ArrayList<>(Arrays.asList(nombres.split(",")));
        System.out.println("Nombres ingresados: ");
        for(String nombre : listaNombres){
            System.out.println(nombre + " ");
        }
         */

        //Desafio 18
        /*
        ArrayList<Integer> enteros = new ArrayList<>();
        enteros.addAll(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
        System.out.println("Enteros elegidos: " + enteros.toString());
        int sumaTotal = 0;
        for(int entero : enteros){
            sumaTotal += entero;
        }
        double promedio = sumaTotal/enteros.size();
        System.out.println("Promedio final: " + promedio);
         */

        //Desafio 19
        /*
        HashMap<Integer,String> productos = new HashMap<>();
        productos.put(1,"pescado");
        productos.put(2,"carne");
        productos.put(3,"verdura");
        for (HashMap.Entry<Integer,String> entry : productos.entrySet()){
            System.out.println("Clave: " + entry.getKey() + " Nombre " + entry.getValue());
        }
         */

        //Desafio 20
        /*
        HashSet<String> ciudades = new HashSet<>();
        ciudades.add("montevideo");
        ciudades.add("palmira");
        ciudades.add("colonia");
        if(ciudades.contains("colonia")){
            System.out.println("Ciudades contiene 'Colonia'");
        }
        else {
            System.out.println("Ciudades no contiene 'Colonia'");
        }
         */

        //Ejercicio 21
        /*
        LinkedList<String> tareas = new LinkedList<>();
        tareas.add("Comer");
        tareas.add("Bañarme");
        tareas.add("Ir al ifd");
        tareas.remove(0);
        System.out.println("Tarea actual: " + tareas.get(1));
         */

        //Ejercicio 22
        /*
        TreeMap<String,String> DiccionarioTradutor = new TreeMap<>();
        DiccionarioTradutor.put("Dog","Perro");
        DiccionarioTradutor.put("Cat","Gato");
        DiccionarioTradutor.put("Fish", "Pez");

        for (String key : DiccionarioTradutor.keySet()){
            System.out.println("Clave: " + key + ", Valor: " + DiccionarioTradutor.get(key));
        }
        */

        //Ejercicio 23
        /*
        ArrayList<Double> precios = new ArrayList<>();
        precios.add(20.0);
        precios.add(6.0);
        precios.add(7.2);
        precios.add(24.9);
        precios.add(6.3);

        Iterator<Double> iterador = precios.iterator();
        double sumaTotal = 0;
        int cantidad_datos = 0;
        while(iterador.hasNext()){
            double actual = iterador.next();
            sumaTotal += actual;
            cantidad_datos ++;
        }
        double promedio = sumaTotal / cantidad_datos;
        System.out.println("Datos ingresados: " + precios.toString());
        System.out.println("El promedio final: " + promedio);
        */

        //Ejercicio 24
        /*
        HashMap<String,String> agenda = new HashMap<>();
        agenda.put("Carlos","099 222 111");
        agenda.put("Migel", "099 333 222");
        agenda.put("Rodrigo", "099 444 333");

        for (String key : agenda.keySet()){
            System.out.println("Nombre: " + key + ", Numero: " + agenda.get(key));
        }
        */
    }
}