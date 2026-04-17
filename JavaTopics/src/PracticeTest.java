import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class PracticeTest implements Work {
	
	private final int num1;
	static int num = 10;
	
	// public PracticeTest() {}
	public PracticeTest(int number)
	{
		this.num1 = number;
	}
	
	public int getNum1()
	{
		return this.num1;
	}
	@Override
	public void doSomething()
	{
		System.out.println("Doing something");
	}
	
	public static boolean checkNum(int num)
	{
		return (num > 0 ? true : false);
	}
	public static void main(String[] args) {

		List<Integer> myInts = Arrays.asList(-2, -1, 0, 1, 2, 3);
		
		myInts.forEach(num -> System.out.println(checkNum(num)) );
		
		/*10
		 *30 
		 *10
		 *10
		 */
		
		
		// Below object creation is not supported as the properties are defined final and we cannot have non-param constructor
//		PracticeTest obj = new PracticeTest();
//		PracticeTest obj3 = new PracticeTest();
		PracticeTest obj4 = new PracticeTest(1000);
		
//		System.out.println(obj.num);
//		obj3.num = obj3.num+20;
		num = num + 20;
//		System.out.println(obj3.num);
		System.out.println(obj4.num);
//		System.out.println(obj.num);
		
		System.out.println("----------------#######-------------------");
		
		// num1 = 20
		
//		System.out.println(obj.num1); // 20
//		obj3.num1 = obj3.num1+100;
//		System.out.println(obj3.num1); // 120
//		System.out.println(obj4.num1); // 20
//		System.out.println(obj.num1); // 20
//		System.out.println(obj.getNum1());
		
		
		
//		obj.doSomething();
//		
//		Work obj1 = new PracticeTest();
//		obj1.doSomething();

		PracticeTest t1 = new PracticeTest(10);
		t1.dm();
		
		Work.dm1();
		
		
	}

}
