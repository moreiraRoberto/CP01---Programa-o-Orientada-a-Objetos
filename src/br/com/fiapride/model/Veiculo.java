package br.com.fiapride.model;

public class Veiculo {

// 1.1 Fiz o ajuste do nome dos atributos para melhor identificação.
// Atualizei os atributos também como private para melhorar a segurança do código
	
	private String proprietario;
    private String placa;
    private double nivelCombustivel;
    
// 1.2 Neste ponto torno obrigatorio as informação proprietario, placa e nivelCombustivel para a criação do objeto

    public Veiculo(String proprietario, String placa, double nivelCombustivel) {
        this.proprietario = proprietario;
        this.placa = placa;
        setNivelCombustivel(nivelCombustivel);
    }
        
// 1.3 Aplicação do Get e Set para os atributos do veiculo
        
        public String getProprietario() {
            return proprietario;
        }

        public void setProprietario(String proprietario) {
            this.proprietario = proprietario;
        }

        public String getPlaca() {
            return placa;
        }

        public void setPlaca(String placa) {
            this.placa = placa;
        }

        public double getNivelCombustivel() {
            return nivelCombustivel;         }
        
//1.4 Aqui validaremos se tem valor negativo, ou seja, o combustível não pode ser negativo
        
        public void setNivelCombustivel(double combustivel) {
            if (combustivel >= 0) {
                this.nivelCombustivel = combustivel;
            } else {
                System.out.println("Erro: O nível de combustível não pode ser negativo.");
            }
        }       

// 1.5. Aqui professor é a melhora da formúla do estágiario
// Criei o "abastecer", onde eu valido se a qtd > 0 , seguimos += quantidade. Agora qtd <0 não temos como seguir
// O mesmo para "consumirCombustivel", no meu entender a "void gasta" do estágiario, buscava saber quando foi gasto, ou o quanto foi consumido.
        
        
        public void abastecer(double quantidade) {
            if (quantidade > 0) {
                this.nivelCombustivel += quantidade;
                System.out.println("Abastecimento realizado: +" + quantidade);
            }
        }

        public void consumirCombustivel(double quantidade) {
            if (this.nivelCombustivel >= quantidade) {
                this.nivelCombustivel -= quantidade;
            } else {
                System.out.println("Erro: Combustível insuficiente para a viagem!");
            }
        }
        
}
