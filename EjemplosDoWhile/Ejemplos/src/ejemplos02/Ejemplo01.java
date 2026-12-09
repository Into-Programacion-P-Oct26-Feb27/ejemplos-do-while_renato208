/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        int contador = 1;
        int suma = 0;
        String informe = "";
        do {
            //informe = String.format("%s%d\n", informe, contador);
            //informe = String.format("%d\n", contador);
            
            suma = suma + contador;
            contador = contador + 1;
        } while (contador <= 10); 
        informe = String.format("%sLa suma es: %d", informe, suma);
        System.out.printf("%s\n", informe);
    }

}
/*
1) informe: La linea 31 acumula las cadenas, permitiendo que el contador 
se guarde se forma sucesiva en el informe para al final presentar todos los
valores que tomo "contador" en el ciclo.

2) informe: La linea 32 no acumula cadenas ya que unicamente esta 
sobrescribiendo un valor sobre el anterior, reemplazando los valores de 
contador en cada vuelta que da.
*/