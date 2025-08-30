package javaprograms;
import java.util.*;

public class greeting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int time= sc.nextInt();
	    String greetings = time >= 5 && time<=12?"Good Morning"
	    		           :time>= 12 && time <= 17?"Good Afternoon"
	    		        		   :time>= 17 && time<=22?"Good Evening"
	    		        				   : "Good night";
        System.out.println(greetings);
	    		        						   
        sc.close();
	}

}
