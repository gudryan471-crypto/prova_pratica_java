package industria;

public class Maquina {
	
	private String nome;
	private String setor;
	private String status;
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		if (nome != null && !nome.trim().isBlank()) {
			this.nome = nome;			
		}
		
		else {
			System.out.println("Nome Inválido! (nulo ou vazio)");
		}
	}
	
	public String getSetor() {
		return setor;
	}
	
	public void setSetor(String setor) {
		if (setor != null && !setor.trim().isBlank()) {
			this.setor = setor;			
		}
		
		else {
			System.out.println("Setor Inválido! (nulo ou vazio)");
		}
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		if (status != null && !status.trim().isBlank()) {
			this.status = status;			
		}
		
		else {
			System.out.println("Status Inválido! (nulo ou vazio)");
		}
	}
	
	public void exibirDados() {
		System.out.println("Nome: "+ getNome());
		System.out.println("Setor: "+ getSetor());
		System.out.println("Status: "+ getStatus());
	}
	

}
