package exerciciosBeecrowd;
import java.util.Scanner;

public class ConversaoTempo {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		int numero = input.nextInt(); 
		
		int hora = numero/3600; // 1 hora tem 3600 segundos!!
		int minutos = (numero%3600)/60; // O que sobra de horas, divido por 60 são os minutos
		int segundos = (numero%3600)%60; // O que sobra dos minutos são os segundos!!
		
	
		System.out.printf("%d:%d:%d\n", hora, minutos, segundos); 
		
		input.close();
		
	}

}
