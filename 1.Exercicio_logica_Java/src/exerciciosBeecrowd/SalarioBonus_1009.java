package exerciciosBeecrowd;
import java.util.Scanner;
public class SalarioBonus_1009 {

	public static void main(String[] args) {
	
		Scanner input = new Scanner(System.in); 
		
		String nomeVendedor = input.next();
		double salarioFixo = input.nextDouble();
		double totalVendido = input.nextDouble();
		
		double salario = totalVendido*0.15+salarioFixo;
		
		System.out.printf("TOTAL = R$ %.2f\n", salario);
		
		
		
		input.close();

	}

}
