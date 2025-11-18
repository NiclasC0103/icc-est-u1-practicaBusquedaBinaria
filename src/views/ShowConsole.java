package views;

import models.Persona;

public class ShowConsole {

    public ShowConsole(){

    }

    public void printArray(int[] arreglo){
        int len = arreglo.length;
        for (int i = 0; i < len; i++) {
            if (i == 0) {
                System.out.print("[" + arreglo[i] + ",");
            } else if (i == len - 1) {
                System.out.println(arreglo[i] + "]");
            } else {
                System.out.print(arreglo[i] + ",");
            }
        }
    }

    public void printArrayPersonas(Persona[] arreglo){
        int len = arreglo.length;
        for (int i = 0; i < len; i++) {
            if (i == 0) {
                System.out.println("[" + arreglo[i] + ",");
            } else if (i == len - 1) {
                System.out.println(arreglo[i] + "]");
            } else {
                System.out.println(arreglo[i] + ",");
            }
        }
    }

    public void showResult(Integer result, int value) {
        if (result==null) {
            System.out.println("El número {" + value + "} No se encontró");
        }else{
            System.out.println("El número {" + value + "} se encontró en la posición: [" + result + "]");
        }
    }

    public void showPersonResult(Integer result, Persona[] name, int age){
        if (result==null) {
            System.out.println("No se encontró la persona " + result);
            
        }else{
            System.out.println("La persona con edad "+ age + " es " + name[result] + " en la posición: [" + result + "]");
        }
    }
    
}
