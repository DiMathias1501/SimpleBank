package dados;

public class Obj {
	
	private final String number;
	private String name;
	private double balance;
	


	
	public Obj(String number, String name, double initialDeposit) {
		if (!number.matches("\\d{4}")){
			throw new IllegalArgumentException(
			 "O numero da conta deve ter exatamente 4 numeros ");}
		this.number = number;
		this.name = name;
		this.balance = initialDeposit;
	}
	public Obj(String number, String name) {
		if (!number.matches("\\d{4}")){
			throw new IllegalArgumentException(
			 "O numero da conta deve ter exatamente 4 numeros ");}
		this.number = number;
		this.name = name;
	}

	public String getNumber() {
		return number;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) {
		if(amount>0) {
			balance += amount;
		}
	}
	
	

	public void withdraw(double amount) {
		if(amount>0) {
			balance -= (amount + 5.0);

		}

	}
	
	public void printAccount() {
	    System.out.println("\n=== Dados da Conta ===");
	    System.out.println("Número: " + number);
	    System.out.println("Titular: " + name);
	    System.out.printf("Saldo: R$ %.2f%n", balance);
	}
}
	

