package BackEnd;

public class ContaNaoEncontradaException extends Exception {
	public ContaNaoEncontradaException() {
		super("Conta não foi encontrada");
	}
}
