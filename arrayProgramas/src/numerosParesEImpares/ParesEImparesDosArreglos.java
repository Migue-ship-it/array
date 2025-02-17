package numerosParesEImpares;
import java.util.Arrays;
import java.util.Scanner;
public class ParesEImparesDosArreglos {
	int random, liSup=500, liInf=1, paresPrimerArreglo=0, imparesPrimerArreglo=0, paresSegundoArreglo=0, imparesSegundoArreglo=0;
	public int arreglos(int cantidadNumeros) {
		Scanner lector = new Scanner(System.in);
		int[] primerArreglo = new int[cantidadNumeros];
		int[]segundoArreglo = new int [cantidadNumeros];
		System.out.println("1°er arreglo: ");
		for (int i = 0; i <primerArreglo.length; i++) {
		random = (int)(Math.random()* liSup + liInf);
		primerArreglo[i] = random;
		System.out.println(primerArreglo[i]);
		var comparacion = primerArreglo[i] %2 ==0? paresPrimerArreglo++: imparesPrimerArreglo++;
		}
		System.out.println("1°er arreglo (en orden ascendente): ");
		Arrays.stream(primerArreglo).sorted().forEach(System.out::println);
		System.out.println("2°do arreglo: ");
		for (int i = 0; i <segundoArreglo.length; i++) {
			random = (int)(Math.random()* liSup + liInf);
			segundoArreglo[i] = random;
			System.out.println(segundoArreglo[i]);
			var otracomparacion = segundoArreglo[i] %2 ==0? paresSegundoArreglo++: imparesSegundoArreglo++;
			}
		System.out.println("2°do arreglo (en orden ascendente: ");
		Arrays.stream(segundoArreglo).sorted().forEach(System.out::println);
		return cantidadNumeros;
	}
	public void comparacionParesEImparesArreglos() {
		System.out.println("Hay "+(paresPrimerArreglo+paresSegundoArreglo)+" numeros pares totales en los arreglos");
		if (imparesPrimerArreglo>imparesSegundoArreglo) {
			System.out.println("El 1°er arreglo tiene mas No. Impares, tiene "+imparesPrimerArreglo);
		}
		else if (imparesPrimerArreglo==imparesSegundoArreglo) {
			System.out.println("Cada arreglo tiene "+imparesPrimerArreglo+" No. Impares");
		} else {
			System.out.println("El 2°do arreglo tiene mas No. Impares, tiene "+imparesSegundoArreglo);
		}
	}
}