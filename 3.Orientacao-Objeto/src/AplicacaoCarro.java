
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
		
		
		System.out.println(c1.ano);
		

	}

}
