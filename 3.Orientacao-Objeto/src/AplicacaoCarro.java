
import java.util.Scanner;
public class AplicacaoCarro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		
		Carro c1, c2 ; 
		
		c1 = new Carro();
		c2 = new Carro();
		
		// cadastro dos carros
		
		
		c1.marca = "Fiat";
		c1.modelo = "Argo";
		c1.ano = 2026;
		c1.km = 0;
		c1.placa = "BND-2614";
		c1.cor = "Green";
		c1.tipoCombustivel = "Gasolina";
		c1.preco = 90000;
		
		
		c2.marca = "BYD";
		c2.modelo = "E360";
		c2.ano = 2025;
		c2.km = 150000;
		c2.placa = "YAD-2614";
		c2.cor = "BLACK";
		c2.tipoCombustivel = "Eletrico";
		c2.preco = 250.00;
		
		// exibir estoque 
		
		c1.exibirAnuncio();
		System.out.println("========================");
		c2.exibirAnuncio();
		
		// 
		
		double entrada = c1.entrada;
		int mesesParcelamento = c1.mesesParcelamento;
		
		
		System.out.print("Entrada: ");
		entrada = input.nextDouble();
		System.out.print("Quantos meses deseja parcelar: ");
		mesesParcelamento = input.nextInt();		
		
		double orcamento = c1.simularFinanciamento(entrada, mesesParcelamento);
		
		c1.exibirOrcamento(entrada, mesesParcelamento);
		
		
		System.out.println("===== ORÇAMENTO =====");
		
		
		input.close();
		
		

	}

}
