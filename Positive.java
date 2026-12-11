package DAY1;
import java.util.Arrays;

public class Positive{
	public static void main(String[] args) {
		int[] arr1= {10,20,30,40,50};
		int positive=0;
		int negative=0;
		for(int num : arr1) {
			if(num>0)
			{
				positive+=1;;
			}
			else {
				negative+=1;
			}
			
		
		}
		System.out.print("Positive count:" + positive+"\n");
		System.out.print("Negative count:" + negative);
	}

}
