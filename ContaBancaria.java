package encapsulamento;

public class ContaBancaria {

	private double consultarSaldo;
	private String entrar;
	private double saque;
	private double deposito;
	private double dinheiro;
	private String sair;

	public void deposito() {
		System.out.println("O seu depósito no valor de: " + dinheiro + "de" + deposito);

	}

	public ContaBancaria(double consultarSaldo, String entrar, double saque, double deposito, double dinheiro,
			String sair) {
		this.consultarSaldo = consultarSaldo;
		this.entrar = entrar;
		this.saque = saque;
		this.deposito = deposito;
		this.dinheiro = dinheiro;
		this.sair = sair;
	}

	public double getConsultarSaldo() {
		return consultarSaldo;
	}

	public String getEntrar() {
		return entrar;
	}

	public void setEntrar(String entrar) {
		this.entrar = entrar;
	}

	public double getSaque() {
		return saque;
	}

	public void setSaque(double saque) {
		this.saque = saque;
	}

	public double getDeposito() {
		return deposito;
	}

	public void setDeposito(double deposito) {
		this.deposito = deposito;
	}

	public double getDinheiro() {
		return dinheiro;
	}

	public void setDinheiro(double dinheiro) {
		this.dinheiro = dinheiro;
	}

	public String getSair() {
		return sair;
	}

	public void setSair(String sair) {
		this.sair = sair;
	}

}
