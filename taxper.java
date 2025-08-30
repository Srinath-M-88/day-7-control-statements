package javaprograms;
import java.util.*;

public class taxper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double inc = sc.nextInt();
		double tax =tax = (inc <= 300000) ? 0
	            : (inc <= 1000000) ? (inc - 300000) * 0.05
	                    : (inc <= 2000000) ? ((700000 * 0.05) + (inc - 1000000) * 0.10)
	                    : ((700000 * 0.05) + (1000000 * 0.10) + (inc - 2000000) * 0.15);

	                // Apply 1% bonus on tax if income >= 20,00,000
	                tax = (inc >= 2000000) ? tax * 1.01 : tax;
		
		sc.close();
		System.out.println(tax);
		

	}

}
