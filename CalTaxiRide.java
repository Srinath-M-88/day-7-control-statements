package javaprograms;
import java.util.*;

public class CalTaxiRide {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int dist = sc.nextInt();
		double Rate = dist <= 2?50
					:dist<=10?(50+(dist-2)*15)
							:(50+(8*15)+(dist-10)*10);
		Rate = (dist>20)?Rate*0.95:Rate;
		
		System.out.println("total rate"+Rate);
		sc.close();  
	}

}
