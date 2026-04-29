package exerciciosBeecrowd;
import java.util.Scanner;

public class IdadeDias_1020 {

	public static void main(String[] args) {
		
		int anos, meses, dias, resto,restoDias; 		
		
		
		Scanner input = new Scanner(System.in);
		
		int idade = input.nextInt(); 
		
		anos = idade/365;
		resto = idade%365;
		meses = resto/30;
		dias = resto%30;
		
		System.out.printf("%d ano(s)\n", anos);
		System.out.printf("%d mes(es)\n", meses);
		System.out.printf("%d dia(s)\n", dias);
		
		
		input.close();
	
		

	}

}
