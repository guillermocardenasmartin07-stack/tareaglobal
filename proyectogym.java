package proyectofinal;
import java.util.Arrays;
import java.util.Scanner;
public class proyectogym {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String[] nombres = {"Ana", "Maria", "Claudia", "Alba", "Lucia"};
		int[] edades = {18,17,19,21,23};
		int[] tipoCuota = {1, 2, 1 ,3, 3};
		int acumulador = 0;
		for (int i = 0; i < nombres.length; i++) {
			System.out.println("[nombre:" +nombres[i] + ", edad: " + edades[i] + ", tipo de cuota :" + tipoCuota[i] +", el precio de la cuota es: " + precioCuota(tipoCuota[i]) + "$]");
		}
		for (int i = 0; i < tipoCuota.length; i++) {
			acumulador = acumulador + precioCuota(tipoCuota[i]);
			
		}
		System.out.println("el gimnasio ingresa al mes:" +acumulador);

		double acumuladorEdad = 0;
		for (int i = 0; i < edades.length; i++) {
		acumuladorEdad = acumuladorEdad + edades[i];
		}
			double media = acumuladorEdad / edades.length;
			System.out.println("la media de las edades es : " + media);
		int menu;
		do {
			System.out.println("1.Ver socios");
			System.out.println("2.Ver horario");
			System.out.println("0.salir");
			menu=sc.nextInt();
			switch (menu) {
			case 1:
				System.out.println(Arrays.toString(nombres));
				break;
			case 2:
				System.out.println("Lunes : 8-22"
						+ "\nmartes : 8-22"
						+ "\nmiercoles : 8-22"
						+ "\njueves : 8-22"
						+ "\nviernes : 8-22"
						+ "\nSabado : 8-15"
						+ "\ndomingo : cerrado");
				break;
			case 3:
				System.out.println("Gracias por su interés");
				break;
			default :
				System.out.println("Esta opcion no esta disponible");
			}
		} while (menu != 0);
	}
		
		
					
		

	
	public static int precioCuota(int tipo) {
		int precio;
		switch(tipo) {
		case 1:
			precio = 20;
			break;
		case 2:
			precio = 35;
			break;
		case 3:
			precio = 50;
			break;
		default:
			precio = 0;
			return precio;
}
		return precio;
		
	}
	
	}
