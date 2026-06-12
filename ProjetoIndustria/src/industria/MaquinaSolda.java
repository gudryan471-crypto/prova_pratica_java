package industria;

public class MaquinaSolda extends Maquina{
	
	private String tipoSolda;

	public String getTipoSolda() {
		return tipoSolda;
	}

	public void setTipoSolda(String tipoSolda) {
		if (tipoSolda != null && !tipoSolda.trim().isBlank()) {
			this.tipoSolda = tipoSolda;			
		}
		
		else {
			System.out.println("Tipo de Solda Inválido! (nulo ou vazio)");
		}
	}
	
	@Override
	public void exibirDados() {
		System.out.println("== MAQUINA DE SOLDA ==");
		super.exibirDados();
		System.out.println("Tipo de solda: "+ getTipoSolda());
	}

}
