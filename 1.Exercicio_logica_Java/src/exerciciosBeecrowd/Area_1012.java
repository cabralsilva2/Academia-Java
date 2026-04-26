package exerciciosBeecrowd;
import java.util.Scanner;

public class Area_1012 {

	public static void main(String[] args) {
		
		double a, b, c, areaTriangulo, areaCirculo,areaTrapezio, areaQuadrado,areaRetangulo;  
		double pi = pi = 3.14159;
		
		
		Scanner input = new Scanner(System.in);
		
		// a) a área do triângulo retângulo que tem A por base e C por altura.  
		
		a = input.nextDouble();
		b = input.nextDouble();
		c = input.nextDouble();
		
		areaTriangulo = (c*a)/2;
		System.out.printf("TRIANGULO: %.3f\n" , areaTriangulo ); 		
		
		//b) a área do círculo de raio C. (pi = 3.14159) 
				
		areaCirculo = pi*c*c;
		System.out.printf("CIRCULO: %.3f\n" , areaCirculo ); 	
				
		//c) a área do trapézio que tem A e B por bases e C por altura.
		areaTrapezio = (a+b)*c/2;
		System.out.printf("TRAPEZIO: %.3f\n" , areaTrapezio );
				
		//d) a área do quadrado que tem lado B 		
		areaQuadrado = b*b;
		System.out.printf("QUADRADO: %.3f\n" , areaQuadrado );  
		
		//e) a área do retângulo que tem lados A e B.
		
		areaRetangulo = a*b; 
		System.out.printf("RETANGULO: %.3f\n" , areaRetangulo );  
		
		input.close();


	}
}