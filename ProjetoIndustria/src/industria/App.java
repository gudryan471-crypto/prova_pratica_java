package industria;

public class App {

	public static void main(String[] args) {
		
		MaquinaCorte maquinaCorte1 = new MaquinaCorte();
		
		maquinaCorte1.setNome("Corte Maximo~");
		maquinaCorte1.setSetor("Corte");
		maquinaCorte1.setStatus("Em operação");
		maquinaCorte1.setTipoCorte("Plasma");
		
		
		MaquinaSolda maquinaSolda1 = new MaquinaSolda();
		
		maquinaSolda1.setNome("Soldadora PV");
		maquinaSolda1.setSetor("Soldagem");
		maquinaSolda1.setStatus("Disponível");
		maquinaSolda1.setTipoSolda("Arco submerso");
		
		maquinaCorte1.exibirDados();
		System.out.println();
		maquinaSolda1.exibirDados();
	}

}
