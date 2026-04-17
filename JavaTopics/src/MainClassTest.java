
enum Status {
	APPROVED,
	REJECTED
}
public class MainClassTest {
	
	static boolean checkStatus(Status obj)
	{
		if(obj == Status.APPROVED)
			return true;
		return false;
	}
	
	static boolean checkStatus2(Status obj)
	{
		if(obj.equals(Status.APPROVED))
			return true;
		return false;
	}

	public static void main(String[] args) {
		
		int rows = 5;
		int counter = 0;
		for(int i=1;i<=rows;i++)
		{
			counter = i;
			for(int j=1;j<=i;j++)
			{
				System.out.print(counter++);
			}
			System.out.println();

		}
		
//		System.out.println(MainClassTest.checkStatus2(null));
	}

}
