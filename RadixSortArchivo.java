import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RadixSortArchivo {

    // Imprimir arreglo
    public static void mostrar(int[] arr) {
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    
    // COUNTING SORT
    public static void countingSort(int[] arr, int pos) {
        int n = arr.length;
        int[] salida = new int[n];
        int[] conteo = new int[10];  // Dígitos 0–9

       
        for (int i = 0; i < n; i++) {
            int digito = (arr[i] / pos) % 10;
            conteo[digito]++;
        }

     
        for (int i = 1; i < 10; i++) {
            conteo[i] += conteo[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digito = (arr[i] / pos) % 10;
            salida[conteo[digito] - 1] = arr[i];
            conteo[digito]--;
        }

       
        for (int i = 0; i < n; i++) {
            arr[i] = salida[i];
        }
    }

    // RADIX SORT
  
    public static void radixSort(int[] arr) {
        int max = arr[0];

      
        for (int n : arr) {
            if (n > max) max = n;
        }

       
        for (int pos = 1; max / pos > 0; pos *= 10) {
            countingSort(arr, pos);
        }
    }


    public static void main(String[] args) throws IOException {

        Files archivo = new Files();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("RADIX SORT");
        System.out.println("------------");

        System.out.print("Nombre del archivo a leer: ");
        String nombre = br.readLine();

        // Leer archivo
        int[] datos = archivo.fileToIntArray(nombre);

        System.out.println("Contenido del arreglo:");
        mostrar(datos);

        // Ordenar
        System.out.println();
        radixSort(datos);

        System.out.println("\nDatos ordenados:");
        mostrar(datos);
    }
}
