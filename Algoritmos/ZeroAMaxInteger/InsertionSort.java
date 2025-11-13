package Algoritmos.ZeroAMaxInteger;
import utils.IO;

public class InsertionSort {
    public static void algoritmos(){
        
        System.out.println("#### INSERTION SORT ####\n");        
        System.out.println("Valores de 0 - 2147483647 \n");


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
        int[] array = IO.gerarValoresAleatorios(100, 0, Integer.MAX_VALUE-1);
        long tempoInicio = IO.medirTempoIniciar();
        IO.insertionSort(array);
        double tempo = IO.medirTempoFinalizarSegundos(tempoInicio);
        IO.imprimirTempo(100, tempo);
        
        
    }

    public static void mil(){
        int[] array = IO.gerarValoresAleatorios(1000, 0, Integer.MAX_VALUE-1);
        long tempoInicio = IO.medirTempoIniciar();
        IO.insertionSort(array);
        double tempo = IO.medirTempoFinalizarSegundos(tempoInicio);
        IO.imprimirTempo(1000, tempo);

    }

    public static void dezMil(){
        int[] array = IO.gerarValoresAleatorios(10000, 0, Integer.MAX_VALUE-1);
        long tempoInicio = IO.medirTempoIniciar();
        IO.insertionSort(array);
        double tempo = IO.medirTempoFinalizarSegundos(tempoInicio);
        IO.imprimirTempo(10000, tempo);

    }

    public static void cemMil(){
        int[] array = IO.gerarValoresAleatorios(100000, 0, Integer.MAX_VALUE-1);
        long tempoInicio = IO.medirTempoIniciar();
        IO.insertionSort(array);
        double tempo = IO.medirTempoFinalizarSegundos(tempoInicio);
        IO.imprimirTempo(100000, tempo);


    }

    public static void umMilhao(){
        int[] array = IO.gerarValoresAleatorios(1000000, 0, Integer.MAX_VALUE-1);
        long tempoInicio = IO.medirTempoIniciar();
        IO.insertionSort(array);
        double tempo = IO.medirTempoFinalizarSegundos(tempoInicio);
        IO.imprimirTempo(1000000, tempo);
    }
    
    public static void dezMilhoes(){
        int[] array = IO.gerarValoresAleatorios(10000000, 0, Integer.MAX_VALUE-1);
        long tempoInicio = IO.medirTempoIniciar();
        IO.insertionSort(array);
        double tempo = IO.medirTempoFinalizarSegundos(tempoInicio);
        IO.imprimirTempo(10000000, tempo);
    }
}
