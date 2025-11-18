package controllers;

import models.Persona;

public class BusquedaBinaria {
    public Integer busquedaBinaria(int[] arr, int objetivo){
        int izquierda = 0;
        int derecha = arr.length - 1;

        while(izquierda <= derecha){
            int medio = izquierda + (derecha - izquierda) / 2;

            if(arr[medio] == objetivo){
                return medio;
            }else if(arr[medio] < objetivo){
                izquierda = medio + 1; 
            } else {
                derecha = medio - 1;
            }
        }
        return null;
    }

    public Integer busquedaBinariaByAge(Persona[] arr, int objetivo){
        int izquierda = 0;
        int derecha = arr.length - 1;

        while(izquierda <= derecha){
            int medio = izquierda + (derecha - izquierda) / 2;

            for (int i = izquierda; i <= derecha; i++) {
                System.out.print(arr[i].getAge() + " | ");
            }
            System.out.println();

            System.out.print("bajo=" + izquierda + "    alto=" + derecha +
                            "    centro=" + medio + "    valorCentro=" + arr[medio].getAge());

            if(arr[medio].getAge() == objetivo){
                System.out.println(" --> ENCONTRADO");
                return medio;
            } else if(arr[medio].getAge() < objetivo){
                System.out.println(" --> DERECHA");
                izquierda = medio + 1;
            } else {
                System.out.println(" --> IZQUIERDA");
                derecha = medio - 1;
            }
        }
        return null;
    }

}
