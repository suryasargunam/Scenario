package scenario;
import java.util.*;

public class Ebbill {
	public static void main(String[]args){
		int unitsperprice= 6;
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter units");
		int units=sc.nextInt();
		int totalbill= unitsperprice*units; 
		
		
		if(units<100)
		{System.out.println(unitsperprice*units);
		}
		else if(units>=100 && units<=300) {
			//double bill= (unitsperprice*units)*0.05;
		System.out.println(totalbill-(unitsperprice*units*0.05));
		}
		
		else if(units>300)
		{
			System.out.println(totalbill-(unitsperprice*units*0.10));
			
			
		}
		

		
		}
		
		
		
		
		
	}

	
		
			
			
		
		
	


