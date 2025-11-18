package controllers;

import models.Persona;

public class PersonaController {
    public void sortInt(int[] numeros){
        int len = numeros.length;
        int aux;
        for (int i=0; i<len-1; i++)
        {
            boolean hayCambio = false; //swapped
            for (int j=0; j<len-(i+1); j++)
            {
                if(numeros[j]>numeros[j+1])
                {
                    aux=numeros[j];
                    numeros[j]=numeros[j+1];
                    numeros[j+1]=aux;
                    hayCambio=true;
                }
            }
            if (!hayCambio){
                break;
            }
        }
    }

    public void sortPersonByAge(Persona[] personas) {
        int n = personas.length;

        if (n < 2)
            return;

        int medio = n / 2;
        Persona[] izquierda = new Persona[medio];
        Persona[] derecha = new Persona[n - medio];

        System.arraycopy(personas, 0, izquierda, 0, medio);

        for (int i = medio; i < n; i++) {
            derecha[i - medio] = personas[i];
        }

        sortPersonByAge(izquierda);
        sortPersonByAge(derecha);

        int i = 0, j = 0, k = 0;

        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i].getAge() <= derecha[j].getAge()) {
                personas[k++] = izquierda[i++];
            } else {
                personas[k++] = derecha[j++];
            }
        }

        while (i < izquierda.length) {
            personas[k++] = izquierda[i++];
        }

        while (j < derecha.length) {
            personas[k++] = derecha[j++];
        }
    }

}
