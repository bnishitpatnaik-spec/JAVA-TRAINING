package DAY1;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		int[] arr1= {10,20,30,40,50};
		int oddc=0;
		int evenc=0;
		for(int num : arr1) {
			if(num%2==0)
			{
				evenc+=1;;
			}
			else {
				oddc+=1;
			}
			
		
		}
		System.out.print("Odd count:" + oddc+"/n");
		System.out.print("Even count:" + evenc);
	}

}
