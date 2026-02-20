package abs;

class Test1 {
	private int age;
	private double balance;
	private String name;
	
	public void setName(String name) {
		this.name=name;
	}
	public void setBalance(double balance) {
		if(balance>0) {
			throw new IllegalArgumentException("the balance cannot be zero");
		}
		this.balance=balance;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public double getBalance() {
		return balance;
	}
	

}
