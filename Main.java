import utils.IO;

public class Main {
    public static void main(String[] args) {

        int primeiraOpcao = IO.lerValorInteiro("Digite uma opção:\n 1- Zero a Dez Mil\n 2- Zero a MaxInteger\n 3- Rodar todos os algoritmos(Não recomendado)\n\nOpção: ");
        switch (primeiraOpcao) {
            case 1:
                primeiraOpcao();
                break;
            case 2:
                segundaOpcao();
                break;
            case 3:

                // Zero a dez mil
                Algoritmos.ZeroADezMil.BubbleSort.algoritmos();
                Algoritmos.ZeroADezMil.CountingSort.algoritmos();
                Algoritmos.ZeroADezMil.InsertionSort.algoritmos();
                Algoritmos.ZeroADezMil.MergeSort.algoritmos();
                Algoritmos.ZeroADezMil.QuickSort.algoritmos();
                Algoritmos.ZeroADezMil.RadixSort.algoritmos();
                Algoritmos.ZeroADezMil.SelectionSort.algoritmos();

                //Zero a max integer
                Algoritmos.ZeroAMaxInteger.BubbleSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.CountingSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.InsertionSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.MergeSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.QuickSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.RadixSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.SelectionSort.algoritmos();

            default:
                break;
        }        
    }
    
    public static void primeiraOpcao(){
        int segundaOpcao = IO.lerValorInteiro("\n\n\n### Zero a Dez Mil ###\n\nSelecione uma opçao: \n 1- Rodar todos os algoritmos 0-10000 (Não recomendado)\n 2- BubbleSort\n 3- CountingSort\n 4- InsertionSort\n 5- MergeSort\n 6- QuickSort\n 7- RadixSort\n 8- SelectionSort\n\nOpção: ");
        switch (segundaOpcao) {
            case 1:

                Algoritmos.ZeroADezMil.BubbleSort.algoritmos();
                Algoritmos.ZeroADezMil.CountingSort.algoritmos();
                Algoritmos.ZeroADezMil.InsertionSort.algoritmos();
                Algoritmos.ZeroADezMil.MergeSort.algoritmos();
                Algoritmos.ZeroADezMil.QuickSort.algoritmos();
                Algoritmos.ZeroADezMil.RadixSort.algoritmos();
                Algoritmos.ZeroADezMil.SelectionSort.algoritmos();
                break;

            case 2:

                Algoritmos.ZeroADezMil.BubbleSort.algoritmos();
                break;

            case 3:

                Algoritmos.ZeroADezMil.CountingSort.algoritmos();                
                break;            

            case 4:
                Algoritmos.ZeroADezMil.InsertionSort.algoritmos();                
                break;

            case 5:

                Algoritmos.ZeroADezMil.MergeSort.algoritmos();                
                break;

            case 6:

                Algoritmos.ZeroADezMil.QuickSort.algoritmos();
                break;
            case 7:

                Algoritmos.ZeroADezMil.RadixSort.algoritmos();
                break;
                       
            case 8:

                Algoritmos.ZeroADezMil.SelectionSort.algoritmos();
                break;

            default:
            
                System.out.println("opção inválida");
                break;
        }
    } 
    
    public static void segundaOpcao(){
        int segundaOpcao = IO.lerValorInteiro("\n\n\n### Zero a MaxInteger ###\n\nSelecione uma opçao: \n 1- Rodar todos os algoritmos 0-MaxInteger (Não recomendado)\n 2- BubbleSort\n 3- CountingSort\n 4- InsertionSort\n 5- MergeSort\n 6- QuickSort\n 7- RadixSort\n 8- SelectionSort\n\nOpção: ");
        switch (segundaOpcao) {
            case 1:

                Algoritmos.ZeroAMaxInteger.BubbleSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.CountingSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.InsertionSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.MergeSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.QuickSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.RadixSort.algoritmos();
                Algoritmos.ZeroAMaxInteger.SelectionSort.algoritmos();
                break;

            case 2:

                Algoritmos.ZeroAMaxInteger.BubbleSort.algoritmos();
                break;

            case 3:

                Algoritmos.ZeroAMaxInteger.CountingSort.algoritmos();                
                break;            

            case 4:
                Algoritmos.ZeroAMaxInteger.InsertionSort.algoritmos();                
                break;

            case 5:

                Algoritmos.ZeroAMaxInteger.MergeSort.algoritmos();                
                break;

            case 6:

                Algoritmos.ZeroAMaxInteger.QuickSort.algoritmos();
                break;

            case 7:

                Algoritmos.ZeroAMaxInteger.RadixSort.algoritmos();
                break;
                       
            case 8:

                Algoritmos.ZeroAMaxInteger.SelectionSort.algoritmos();
                break;

            default:
            
                System.out.println("opção inválida");
                break;
        }
    } 
}
