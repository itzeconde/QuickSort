public class radiosort{
    static void ordenard(int[]numeros, int posicion){

        int tamaño = numeros.length;

        int[] resultado = new int[tamaño];
        int[] conteo = new int[10];

        for (int i =0 ; i < tamaño; i++){
            int digito = (numeros[i]/ posicion) % 10;
            conteo[digito]++;
        }
        for (int i =1; i < 10; i++){
            conteo[i] += conteo[i -1];
        }

        for (int i = tamaño -1; i >=0; i--){
            int digito = (numeros[i]/ posicion) % 10;
            resultado[conteo[digito] -1] = numeros[i];
            conteo[digito]--;
        }

        for (int i =0; i < tamaño; i++){
            numeros[i] = resultado[i];
        }

    }
    static void radiosort(int[] numeros){
        int maximo = numeros[0];
        for(int i = 1; i< numeros.length; i++){
            if (numeros[i] > maximo){
                maximo = numeros[i];
            }
        }
        for (int posicion =1; maximo/ posicion >0; posicion *=10){
            ordenard(numeros, posicion);
        }
    }

    public static void main (String[] args){
        int[] numeros = {170, 45, 75, 90, 802, 24, 2, 66};

        radiosort(numeros);
        
        System.out.println("Array ordenado:");
        for (int num : numeros){
            System.out.print(num + " ");
        }
    }


}