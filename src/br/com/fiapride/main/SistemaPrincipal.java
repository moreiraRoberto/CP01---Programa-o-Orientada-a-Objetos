package br.com.fiapride.main;
import br.com.fiapride.model.Veiculo;

public class SistemaPrincipal {

	public static void main(String[] args) {

//2.1 Vou criar um objeto da forma correta
		
		Veiculo carro1 = new Veiculo("Russo Passapusso", "SAL-1234", 20.0);//Coloquei inicial de 20
		
        
//2.2 Inserindo valores para abastecer e consumirCombustivel.
        carro1.abastecer(50);
        carro1.consumirCombustivel(30);
       
        
//2.3 Mostrando na tela o Veículo cadastrado
        System.out.println("\n--- Relatório Final ---");
        System.out.println("Dono: " + carro1.getProprietario());
        System.out.println("Placa: " + carro1.getPlaca());
        System.out.println("Nível do Combustível: " + carro1.getNivelCombustivel() + "L");
	}

}
