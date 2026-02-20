package abs;
abstract class bank{
	double balance;
	String n="Muthu";
	String a="1293747";
	public abstract void balance (double amount);
	public void cusDetails() {
		System.out.println("--"+n+"::"+a);
	}
}
class View extends bank{
	int w=1000;
	public void balance(double amount) {
		if(amount<w) {
			System.out.println("insufficent balance");
		}
		balance=amount-w;
		System.out.println("The balance is :"+balance);
	}
}
 
public class Abs_demo {
public static void main(String args[]) {
	bank ref=new View();
	ref.cusDetails();
	ref.balance(5000);
}
}
 
 