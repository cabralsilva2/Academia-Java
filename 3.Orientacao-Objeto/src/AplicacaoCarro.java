
public class AplicacaoCarro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Carro c1, c2 ; 
		
		c1 = new Carro();
		c2 = new Carro();
		
		
		c1.marca = "Fiat";
		c1.modelo = "Argo";
		c1.ano = 2026;
		c1.km = 0;
		c1.placa = "BND-2614";
		c1.cor = "Green";
		c1.tipoCombustivel = "Gasolina";
		c1.preco = 59.000;
		
		
		c2.marca = "BYD";
		c2.modelo = "E360";
		c2.ano = 2025;
		c2.km = 150.00;
		c2.placa = "YAD-2614";
		c2.cor = "BLACK";
		c2.tipoCombustivel = "Eletrico";
		c2.preco = 250.00;
		
		// Método do tipo void, não precisa 
		
		c1.exibirAnuncio();
		System.out.println("========================");
		c2.exibirAnuncio();
		
		

	}

}
