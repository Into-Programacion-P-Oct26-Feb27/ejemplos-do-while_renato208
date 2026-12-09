/*
 Este programa genera el resultado de
 4 elevado a la potencia 3
 Donde número = 4 y potencia = 3

 Agregar los cambios necesarios para que tanto número y potencia 
 sean ingresados por teclado por el usuario.
 */
package ejemplos02;
/**
 *
 * @author reroes
 */
import java.util.Scanner;

public class Ejemplo05 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // 2. numero, i[0, n]
        int numero;
        // 3. potencia, i[0, n]
        int potencia;
        // 6. resultado, i[0, n]
        int resultado;
        // numero <-- 4
        System.out.println("Ingresa la base de la potencia:");
        numero = entrada.nextInt();
        
        // 8. potencia <-- 3
        System.out.println("Ingresa el exponente de la potencia:");
        potencia = entrada.nextInt();
        
        if (potencia >= numero){
            numero = 4;
            potencia = 3;
        }
        // 9. resultado <-- 1
        resultado = 1;

        int contador = 1;

        do {
            resultado = resultado * numero;
            contador = contador + 1;
        } while (contador <= potencia);

        System.out.printf("%d\n", resultado);
    }
}
