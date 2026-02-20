package abs;
 
class SBI{
	private int age;
	private String name;
	private double balance;
	
	public void setage(int age) {
		this.age=age;
		
	}
	public void setbalance(double balance) {
		if(balance<0)
			throw new IllegalArgumentException("balance it should be above 0");
		this.balance=balance;
	}
	public void setname(String name) {
		this.name=name;
		System.out.println("name: "+this.name+" \nAge:"+this.age+"\nBalance:"+this.balance);
	}
	public void deposite(double amount) {
		this.balance=this.balance+amount;
	}
	public void widthdraw(double amount) {
		if(this.balance<amount) {
			throw new IllegalArgumentException("Insufficient balance check balance and try again");
		}
			this.balance=this.balance-amount;
	}
	public String getName() {
 
		System.out.println("hello");
		return name;
	}
	public double getBalance() {
	return balance;
	}
 
	public int getAge() {
		return age;
	}
}
public class Encapsulations {
	public static void main(String args[]) {
	SBI c=new SBI();
	c.setage(21);
	c.setbalance(10000);
	String name="Muthumalai";
	c.setname(name);
	System.out.println("hello");
	int age=c.getAge();
	double balance=c.getBalance();
	name=c.getName();
	System.out.println(name+""+age +"" +balance);
	
	}
}
 
 