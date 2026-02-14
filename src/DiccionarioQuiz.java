import java.util.HashMap;
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class DiccionarioQuiz {
    public static void main(String[] args) {

        HashMap<String, String> diccionario = new HashMap<>();


        diccionario.put("hola", "hello");
        diccionario.put("adios", "goodbye");
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("rojo", "red");
        diccionario.put("azul", "blue");
        diccionario.put("verde", "green");
        diccionario.put("manzana", "apple");
        diccionario.put("banana", "banana");
        diccionario.put("libro", "book");
        diccionario.put("computadora", "computer");
        diccionario.put("amigo", "friend");
        diccionario.put("familia", "family");
        diccionario.put("comida", "food");
        diccionario.put("agua", "water");
        diccionario.put("ciudad", "city");
        diccionario.put("pais", "country");
        diccionario.put("feliz", "happy");
        diccionario.put("triste", "sad");



        List<String> palabrasEspanol = new ArrayList<>(diccionario.keySet());


        Random random = new Random();
        List<String> palabrasSeleccionadas = new ArrayList<>();
        while (palabrasSeleccionadas.size() < 5) {
            int indice = random.nextInt(palabrasEspanol.size());
            String palabra = palabrasEspanol.get(indice);
            if (!palabrasSeleccionadas.contains(palabra)) {
                palabrasSeleccionadas.add(palabra);
            }
        }


        Scanner scanner = new Scanner(System.in);

        int correctas = 0;
        int incorrectas = 0;


        for (String palabraEsp : palabrasSeleccionadas) {
            System.out.print("¿Cuál es la traducción al inglés de '" + palabraEsp + "'? ");
            String respuestaUsuario = scanner.nextLine().trim().toLowerCase();

            String traduccionCorrecta = diccionario.get(palabraEsp).toLowerCase();

            if (respuestaUsuario.equals(traduccionCorrecta)) {
                System.out.println("¡Correcto!");
                correctas++;
            } else {
                System.out.println("Incorrecto. La traducción correcta es: " + traduccionCorrecta);
                incorrectas++;
            }
        }

        // Mostrar resultados
        System.out.println("\nRespuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);

        scanner.close();
    }
}