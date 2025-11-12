package utils;
import java.util.Arrays;
import java.util.Random;

public class IO{


    public static void imprimirTempo(int qtdElementos ,double tempo){
        System.out.println("==== " + qtdElementos + " ELEMENTOS ====");
        System.out.println("Tempo: " + tempo + " segundos\n");
    }

    public static int[] gerarValoresAleatorios(int n, int valor_min, int valor_max) {
        Random random = new Random();
        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            // Gera um número aleatório entre min (inclusivo) e max (inclusivo),
            //   e salva na posição i do vetor
            vetor[i] = random.nextInt(valor_max - valor_min + 1) + valor_min;
        }
        
        return vetor;
    }

    //Chamar para começar a contar o tempo
    public static long medirTempoIniciar(){
        long tempo_inicio = System.currentTimeMillis();

        return tempo_inicio;
    }

    //Chamar para parar de contar o tempo
    public static double medirTempoFinalizarSegundos(long tempo_inicio){
        long tempo_fim = System.currentTimeMillis();

        double duracao_segundos = (tempo_fim - tempo_inicio) / 1000.0;

        return duracao_segundos;
    }

   
    // ------------------ BUBBLE SORT ------------------
    public static int[] bubbleSort(int[] arr) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        int n = sorted.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted[j] > sorted[j + 1]) {
                    int temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return sorted;
    }

    // ------------------ INSERTION SORT ------------------
    public static int[] insertionSort(int[] arr) {
        int[] sorted = Arrays.copyOf(arr, arr.length);

        for (int i = 1; i < sorted.length; i++) {
            int key = sorted[i];
            int j = i - 1;
            while (j >= 0 && sorted[j] > key) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = key;
        }
        return sorted;
    }

    // ------------------ SELECTION SORT ------------------
    public static int[] selectionSort(int[] arr) {
        int[] sorted = Arrays.copyOf(arr, arr.length);

        for (int i = 0; i < sorted.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < sorted.length; j++) {
                if (sorted[j] < sorted[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = sorted[minIndex];
            sorted[minIndex] = sorted[i];
            sorted[i] = temp;
        }
        return sorted;
    }

    // ------------------ MERGE SORT ------------------
    public static int[] mergeSort(int[] arr) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        mergeSortRecursive(sorted, 0, sorted.length - 1);
        return sorted;
    }

    private static void mergeSortRecursive(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortRecursive(arr, left, mid);
            mergeSortRecursive(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ------------------ COUNTING SORT ------------------
    public static int[] countingSort(int[] arr) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        int max = sorted[0];
        for (int num : sorted) if (num > max) max = num;

        int[] count = new int[max + 1];
        for (int num : sorted) count[num]++;

        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                sorted[index++] = i;
                count[i]--;
            }
        }
        return sorted;
    }

    // ------------------ RADIX SORT ------------------
    public static int[] radixSort(int[] arr) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        int max = getMax(sorted);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(sorted, exp);
        }
        return sorted;
    }

    private static int getMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) if (num > max) max = num;
        return max;
    }

    private static void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    // ------------------ QUICK SORT ------------------
    public static int[] quickSort(int[] arr) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        quickSortRecursive(sorted, 0, sorted.length - 1);
        return sorted;
    }

    private static void quickSortRecursive(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortRecursive(arr, low, pi - 1);
            quickSortRecursive(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }


}