import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class Files {

    private final String BASE_PATH = "C:\\archivos\\";

    public void writeIntArrayToFile(String filename, int[] array) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BASE_PATH + filename))) {
            for (int num : array) {
                writer.write(num + "\n");
            }
            System.out.println("Archivo guardado: " + BASE_PATH + filename);
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }
    }

    public int[] fileToIntArray(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(BASE_PATH + filename))) {

            return reader.lines()
                    .mapToInt(Integer::parseInt)
                    .toArray();

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
            return new int[0];
        }
    }
}
