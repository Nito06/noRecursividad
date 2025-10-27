package norecursividad;

/**
 *
 * @author Nito
 */
public class noRecursividad {

    // Método para encontrar el n-ésimo número Fibonacci de forma iterativa
    public static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        
        long fib1 = 0;
        long fib2 = 1;
        long resultado = 0;
        
        for (int i = 2; i <= n; i++) {
            resultado = fib1 + fib2;
            fib1 = fib2;
            fib2 = resultado;
        }
        
        return resultado;
    }
    
    // Método para encontrar el máximo común divisor (MCD) de forma iterativa
    public static int mod(int a, int b) {
        // Algoritmo de Euclides iterativo
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a); // Valor absoluto para manejar números negativos
    }
    
    // Método para contar ocurrencias en un arreglo de forma iterativa
    public static int count(Object datos[], int n, Object o) {
        int contador = 0;
        for (int i = 0; i < n; i++) {
            if (datos[i].equals(o)) {
                contador++;
            }
        }
        return contador;
    }
    
    // Método para invertir un arreglo de forma iterativa
    public static void reverse(Object datos[], int inicio, int fin) {
        while (inicio < fin) {
            // Intercambiar elementos
            Object temp = datos[inicio];
            datos[inicio] = datos[fin];
            datos[fin] = temp;
            
            inicio++;
            fin--;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Pruebas Fibonacci ===");
        
        // Fibonacci de 5
        long fib5 = fibonacci(5);
        System.out.println("Fibonacci de 5: " + fib5);
        
        // Fibonacci de 40
        long fib40 = fibonacci(40);
        System.out.println("Fibonacci de 40: " + fib40);
        
        System.out.println("\n = Pruebas Maxico Comun Divisor =");
        
        // MCD de 45 y 75
        int mcd1 = mod(45, 75);
        System.out.println("MCD de 45 y 75: " + mcd1);
        
        // MCD de 47 y 91
        int mcd2 = mod(47, 91);
        System.out.println("MCD de 47 y 91: " + mcd2);
        
        System.out.println("\n= Pruebas conteo de ocurrencias =");
       
        Integer[] arreglo1 = {1, 2, 3, 3, 2, 3, 1};
        int count1 = count(arreglo1, arreglo1.length, 3);
        System.out.println("Ocurrencias de 3 en [1, 2, 3, 3, 2, 3, 1]: " + count1);
      
        int count2 = count(arreglo1, arreglo1.length, 1);
        System.out.println("Ocurrencias de 1 en [1, 2, 3, 3, 2, 3, 1]: " + count2);
        
        Character[] arreglo2 = {'A', 'B', 'C', 'B', 'A', 'B', 'D'};
        int count3 = count(arreglo2, arreglo2.length, 'C');
        System.out.println("Ocurrencias de 'C' en ['A', 'B', 'C', 'B', 'A', 'B', 'D']: " + count3);
       
        int count4 = count(arreglo2, arreglo2.length, 'E');
        System.out.println("Ocurrencias de 'E' en ['A', 'B', 'C', 'B', 'A', 'B', 'D']: " + count4);
        
        System.out.println("\n=== PRUEBAS DE INVERSION DE ARREGLOS ===");
        
        Integer[] arreglo3 = {1, 2, 3, 4, 5};
        System.out.print("Arreglo original [1, 2, 3, 4, 5]: ");
        for (Object num : arreglo3) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        reverse(arreglo3, 0, arreglo3.length - 1);
        
        System.out.print("Arreglo invertido: ");
        for (Object num : arreglo3) {
            System.out.print(num + " ");
        }
        System.out.println();
       
        Character[] arreglo4 = {'A', 'B', 'C', 'D'};
        System.out.print("Arreglo original ['A', 'B', 'C', 'D']: ");
        for (Object letra : arreglo4) {
            System.out.print(letra + " ");
        }
        System.out.println();
        
        reverse(arreglo4, 0, arreglo4.length - 1);
        
        System.out.print("Arreglo invertido: ");
        for (Object letra : arreglo4) {
            System.out.print(letra + " ");
        }
        System.out.println();
    }
}