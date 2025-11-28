/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab7p1_germanfigueroa;

import java.security.SecureRandom;
import java.util.Scanner;

/**
 *
 * @author gafm2
 */
public class Lab7P1_GermanFigueroa {
     public static Scanner entrada = new Scanner(System.in);
     
    public static void main(String[] args) {
        int opcion = 0;
        do{
            System.out.println("BIENVENIDO AL MENU");
            System.out.println("1. Suma de Z");
            System.out.println("2. Matriz Traspuesta");
            System.out.println("3. Rotacion Matricial");
            System.out.println("4. Tablas de Verdad");
            System.out.println("0. Salir");
            System.out.println("Ingrese una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            
            switch(opcion){
                
                case 1->{
                    System.out.println("Suma de Z");
                    
                    
                }
                case 2->{
                    
                }    
                case 3->{
                    
                }    
                case 4->{
                    System.out.println("Tablas de Verdad");
                    
                    System.out.println("Ingrese el numero de filas para la matriz");
                    int tamaño = entrada.nextInt();
                }
                case 0->{
                    System.out.println("Saliendo del programa");
                }
            }
        } while(opcion !=0);
    }
    public static void EjercicioSumaZ(){
        SecureRandom random = new SecureRandom();
    }
    public static void EjercicioMatrizTraspuesta(){
        SecureRandom random = new SecureRandom();
    }
    public static void EjercicioRotacionMatricial(){
        SecureRandom random = new SecureRandom();
    }
    public static void EjercicioTablasVerdad(int tamaño){
        Scanner entrada = new Scanner (System.in);
        SecureRandom random = new SecureRandom();
        if(tamaño < 4){
            int[][] matriz = new int [tamaño][2];
            System.out.println(" p  q  |");
            for(int i = 0; i < tamaño; i++){
                for(int j = 0; j < 2; j++){
                    matriz [i][j] = random.nextInt(2);
                    System.out.print(" [ ");
                    System.out.println(matriz [i][j]);
                    System.out.println(" ] ");
                }
                System.out.println();
            }
            System.out.println("Ingrese una operacion logica: ");
            String operacion = entrada.next();
            int [][] matriz2 = new int [tamaño][3];
            if(operacion.equals(" pvq ")){
                System.out.println(" p  q  |");
                for(int i = 0; i < tamaño; i++){
                    for(int j = 0; j < 2; j++){
                        matriz2[i][j] = matriz[i][j];
                        System.out.print(" [ ");
                        System.out.print(matriz[i][j]);
                        System.out.print(" ] ");
                    }
                    for(int j = 0; j < 3; j++){
                        if(matriz2[i][j] == 1 && matriz2[i][1] == 1){
                           matriz2[i][2] = 1;
                            System.out.print(" [ ");
                            System.out.print(matriz2[i][2]);
                            System.out.println(" ] ");
                            
                        }
                    }
                }
            }
        }
    }
}
