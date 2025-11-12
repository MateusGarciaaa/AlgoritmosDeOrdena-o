package Algoritmos.ZeroAMaxInteger;
import utils.IO;

public class InsertionSort {
    public static void algoritmos(){
        // 100
        cem();
        // 1000
        mil();
        // 10000
        dezMil();
        // 100000
        cemMil();
        // 1000000
        umMilhao();
        // 10000000
        dezMilhoes();
    }

    public static void cem(){
        int[] array = IO.gerarValoresAleatorios(100, 0, Integer.MAX_VALUE);
    }

    public static void mil(){
        int[] array = IO.gerarValoresAleatorios(1000, 0, Integer.MAX_VALUE);
    }

    public static void dezMil(){
        int[] array = IO.gerarValoresAleatorios(10000, 0, Integer.MAX_VALUE);
    }

    public static void cemMil(){
        int[] array = IO.gerarValoresAleatorios(100000, 0, Integer.MAX_VALUE);
    }

    public static void umMilhao(){
        int[] array = IO.gerarValoresAleatorios(1000000, 0, Integer.MAX_VALUE);
    }
    
    public static void dezMilhoes(){
        int[] array = IO.gerarValoresAleatorios(10000000, 0, Integer.MAX_VALUE);
    }
}
