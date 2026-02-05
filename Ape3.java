package Ape3;
import java.util.Scanner;


class APE3 {

    public static void main(String[] args){

        int[][] matrizA = new int[2][3];
        int[][] matrizB = new int[2][3];
        int[][] resultado;


        completarMatrices(matrizA, matrizB);

        resultado = sumaMatriz(matrizA, matrizB);
        System.out.println("\nSuma de matrices:");
        mostrarResultado(matrizA, matrizB, resultado, "+");

        resultado = restaMatriz(matrizA, matrizB);
        System.out.println("\nResta de matrices:");
        mostrarResultado(matrizA, matrizB, resultado, "-");

        resultado = multiplicacionMatriz(matrizA, matrizB);
        System.out.println("\nMultiplicaion de matrices:");
        mostrarResultado(matrizA, matrizB, resultado, "*");
    }

    public static void completarMatrices(int[][] A, int[][] B ){
    
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese los valores de Matriz A");
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                System.out.print("A["+i+"]["+j+"]: ");
                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("Ingrese los valores de Matriz B");
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                System.out.print("B["+ i +"]["+ j +"]: ");
                B[i][j] = sc.nextInt();
            }
        }
    }

    public static int[][] sumaMatriz(int[][] A, int[][] B) {

        int[][] R= new int[2][3];
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                R[i][j] = A[i][j] + B[i][j]; 
           }
        }
        return R;
    }

    public static int[][] restaMatriz(int[][] A, int[][] B) {

        int[][] R= new int[2][3];
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                R[i][j] = A[i][j] - B[i][j]; 
           }
        }

        return R;
    }

    public static int[][] multiplicacionMatriz(int[][] A, int[][] B) {

        int[][] R= new int[2][3];
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                R[i][j] = A[i][j] * B[i][j]; 
           }
        }
        return R;
    }
    
    public static void mostrarResultado(int[][] A, int[][] B, int[][] R, String op){

    for(int i = 0; i < 2; i++){
        for(int j = 0; j < 3; j++){
            System.out.println(
                "A[" + i + "][" + j + "] " + op + 
                " B[" + i + "][" + j + "] = " + R[i][j]
                );
            }   
        }   
    }
}

