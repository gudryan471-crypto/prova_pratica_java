package industria;

public class MaquinaCorte extends Maquina {
	
	private String tipoCorte;

	public String getTipoCorte() {
		return tipoCorte;
	}

	public void setTipoCorte(String tipoCorte) {
		if (tipoCorte != null && !tipoCorte.trim().isBlank()) {
			this.tipoCorte = tipoCorte;			
		}
		
		else {
			System.out.println("Tipo de Corte Inválido! (nulo ou vazio)");
		}
	}
	
	@Override
	public void exibirDados() {
		System.out.println("== MAQUINA DE CORTE ==");
		super.exibirDados();
		System.out.println("Tipo de Corte: "+ getTipoCorte());
	}
	

}
