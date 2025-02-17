package numerosParesEImpares;
import java.util.Scanner;
public class Principal {
	public static void main(String[] args) {
		int cantidadNumeros=0;
		Scanner lector = new Scanner (System.in);
		ParesEImparesDosArreglos obj = new ParesEImparesDosArreglos();
		System.out.print("¿cuantos numeros desea agregar a este programa? ");
		cantidadNumeros = lector.nextInt();
		obj.arreglos(cantidadNumeros);
		obj.comparacionParesEImparesArreglos();
	}
}