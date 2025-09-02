import java.util.ArrayList;

public class Lista {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(10);
        numeros.add(20);
        numeros.add(5);

        int suma = 0;
        for (int numero : numeros) {
            suma += numero;
        }
        System.out.println("La suma de los numeros: " + suma);


        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Felipe");
        nombres.add("Cristian");
        nombres.add("Andres");
        nombres.add("Esteban");

        System.out.println("Usando for");
        for (int i = 0; i<nombres.size();i++) {
            System.out.println(nombres.get(i));
        }

        System.out.println("Usando foreach");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }

        System.out.println("Usando While");
        int i = 0;
        while (i < nombres.size()) {
            System.out.println(nombres.get(i));
            i++;
        }
    }
}


