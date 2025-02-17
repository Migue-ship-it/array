package nombresPersonas;
import java.util.Scanner;
public class NombresPersonas {
	public String nombremaslargo() {
		Scanner lector = new Scanner (System.in);
		String[] nombres = new String[] {"Sol", "Juan", "Jose"};
		var mayor = nombres[0];
		System.out.println("Los nombres agregados al programa son: ");
		for (int i = 0; i < nombres.length; i++) {
			System.out.println((i+1)+". "+nombres[i]);
			if (nombres[i].length()>mayor.length()) {
				mayor=nombres[i];
				System.out.println("Ubicado en la "+(i+1)+"° posicion");
			}
		}
			System.out.print("El nombre con mas caracteres es: "+mayor+" con "+mayor.length()+" caracteres");
			return mayor;
	}
	}