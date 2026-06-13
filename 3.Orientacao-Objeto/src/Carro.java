
public class Carro {

 // Quais as caracteristicas de um carro: 
	
	String marca;
	String modelo;
	double km;
	String cor;
	String tipoCombustivel;
	int ano;
	String placa;
	double preco;	
	double consumo;
	double entrada;
	int mesesParcelamento;
	
	
	
	
	
	// Quais as funcionalidade do carro ou da classe, são os metodos
	
	// Nesse caso, preciso criar um "botão" para executar algo(nesse caso mostrar algo) 
	
	public void exibirAnuncio(){ 
		
		System.out.println("Anuncio do Carro: ");
		System.out.println("Marca : "+ marca);
		System.out.println("Modelo : "+ modelo);
		System.out.println("Preço : "+ preco);
		System.out.println("Consumo : "+ consumo);
		System.out.println("Ano : "+ ano);
		System.out.println("Combustivel : "+ tipoCombustivel);
		
	}
	
	public double simularFinanciamento(double entrada, int mesesParcelamento) {
		
		double valorFinanciado = preco - entrada;
		 System.out.printf("Parcela: R$ %.2f%n" + valorFinanciado/mesesParcelamento);
		
		
		
	}
	
	public void exibirOrcamento(double entrada, int parcelamento) {
		
		
		
		System.out.println("===== ORÇAMENTO =====");
		System.out.println("O Carro: " + modelo); 
		System.out.println("Preço: "+ preco);
		System.out.println("Entrada: " + entrada);
		System.out.println("Meses Parcelamento:" + mesesParcelamento);		
		
		
			
		
		
	}
	
	
	

	
	
	
}
