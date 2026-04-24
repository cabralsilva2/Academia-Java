package exerciciosBeecrowd;
import java.util.Scanner;

public class Salario_1008 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		int quantidadeFuncionarios = input.nextInt(); 
		int horasTrabalhadas = input.nextInt();
		double valorHora = input.nextDouble();
		
		double salario = horasTrabalhadas * valorHora;
		
		System.out.printf("NUMBER = %d\n", quantidadeFuncionarios);
		System.out.printf("SALARY = U$ %.2f\n", salario);
		
		input.close();

	}

}
