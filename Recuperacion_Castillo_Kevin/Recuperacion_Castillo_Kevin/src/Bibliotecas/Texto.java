package Bibliotecas;

public class Texto {
    public static String mayusculas(String texto){
        return texto.toUpperCase();
    }

    public static String minusculas(String texto){
        return texto.toLowerCase();

    }

    public static int contarCaracteres(String texto){
        return texto.length(); 
    }

    public static String invertir(String texto){
        return new StringBuilder(texto).reverse().toString();
    }

    //METODOS PROPIOS 
    public static int contarVocales(String texto) {
    int contador = 0;
    texto = texto.toLowerCase();

    for (int i = 0; i < texto.length(); i++) {
        char letra = texto.charAt(i);

        if ("aeiouáéíóú".indexOf(letra) != -1) {
            contador++;
        }
    }

    return contador;
}
}