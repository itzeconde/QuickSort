public class radiosort{
    static void ordenard(int[]numeros, int posicion){

        int tamaño = numeros.length;

        int[] resultado = new int[tamaño];
        int[] conteo = new int[10];

        for (int i =0 ; i < tamaño; i++){
            int digito = (numeros[i]/ posicion) % 10;
            conteo[digito]++;
        }

    }


}