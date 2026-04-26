package exerciciosBeecrowd;
import java.util.Scanner;

public class Consumo_1014 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Calcule o consumo médio de um automóvel 
		//sendo fornecidos a distância total percorrida (em Km) e o total de combustível gasto (em litros).
		
		Scanner input = new Scanner(System.in);
		
		int distanciaPercorrida = input.nextInt();
		double combustivelGasto = input.nextDouble();  
		
		double consumoMedio = distanciaPercorrida/combustivelGasto;
		
		
		System.out.printf("%.3f\n",consumoMedio,"km/l" );
		
		input.close();

	}

}
