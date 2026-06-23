
public class FibanocciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int n=10;
		int first =0,second =1;
		
		System.out.println("Fibanocci Series");
		
		for(int i=0; i<n;i++)
		{
			System.out.println(first + " ");
			
			int next = first +second;
			first = second;
			second = next;
		}
		
	}

}
