package preciosProductos;
import java.util.Scanner;
public class DescuentosXPrecios {
	public int descuentos(int cantidadproductos) {
		double descuento=0.1, descuentomenor=0.05;
		Scanner lector = new Scanner(System.in);
		System.out.println("¿cuantos productos digitara sus precios? ");
		cantidadproductos = lector.nextInt();
		int [] productos = new int[cantidadproductos];
		int [] productosCarosConDescuento = new int[cantidadproductos];
		for (int i = 0; i < productos.length; i++) {
			System.out.print("Digite el precio del "+(i+1)+"° producto: $");
			productos[i]=lector.nextInt();
		}
		for (int i = 0; i < productosCarosConDescuento.length; i++) {
			var comparacion = productos[i]>=55000? 
			"Aplicando el 10% de descuento al "+(i+1)+"° producto, su precio seria $"+Math.round(productos[i]* descuento):
			"Aplicando el 5% de descuento  al "+(i+1)+"° producto, su precio seria $"+Math.round(productos[i]* descuentomenor);
			System.out.println(comparacion);
		}
		return cantidadproductos;
	}
}