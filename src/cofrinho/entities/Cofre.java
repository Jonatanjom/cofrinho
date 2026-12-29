package cofrinho.entities;

public class Cofre {

	private double saldo;

	public Cofre() {
	}

	public Cofre(Double saldo) {
		super();
		this.saldo = saldo;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void guardar(double valor) {
		if (valor <= 0) {
			System.out.println("Valor negativo, guarde um valor positivo! ");
		} else {
			saldo += valor;
			System.out.println("Você guardou R$: " + valor);
		}
	}

	public void retirar(double valor) {
		if (saldo < valor) {
			System.out.println("Valor insuficiente para saque! ");
							
			}
		else if (valor <= 0) {
			System.out.println("Valor negativo, digite um valor positivo para saque! ");
			
		}
		 else {
			saldo -= valor;
			System.out.println("Você retirou R$: " + valor);
		}
	}

}
