import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Persona> listaPersonas = new ArrayList<>();
        /*
        TODO:
        1. Leer el archivo "personas.csv" usando un BufferedReader.
        2. Saltar la primera línea del archivo (la cabecera).
        3. Por cada línea leída, crear un objeto Persona usando su constructor que recibe una cadena CSV.
        4. Guardar cada Persona en una lista (ArrayList).
        5. Imprimir en consola los datos de todas las personas almacenadas en la lista.
        */


        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("personas.csv"));
            //Saltar la primera línea (cabecera)
            String linea = reader.readLine();
            linea = reader.readLine();


            //Leer el resto de líneas
            while (linea != null) {
                Persona persona = new Persona(linea);
                System.out.println(persona);
                linea = reader.readLine();
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        

        /*
        TODO
        (Opcional) Divide las funcionalidades del main() en métodos y crea un método que pueda pedir datos por
        terminal y almacenarlos en el fichero CSV.
         */





    }
}
