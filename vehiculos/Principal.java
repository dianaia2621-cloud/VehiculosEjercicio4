package vehiculos;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int horas = 3;
		Bicicleta bici = new Bicicleta("Orbea", "MX40", 2.5, "Disco");
		Coche coche = new Coche("Tesla", "Model 3", 15.0, 4, true);
		Patinete patinete = new Patinete("Xiaomi", "Pro2", 5.0, 45);

		System.out.println(bici.descripcion());
		System.out.println("Precio por " + horas + " horas: " + bici.calcularPrecioAlquiler(horas) + "€\n");

		System.out.println(coche.descripcion());
		System.out.println("Precio por " + horas + " horas: " + coche.calcularPrecioAlquiler(horas) + "€\n");

		System.out.println(patinete.descripcion());
		System.out.println("Precio por " + horas + " horas: " + patinete.calcularPrecioAlquiler(horas) + "€");
	}

}
