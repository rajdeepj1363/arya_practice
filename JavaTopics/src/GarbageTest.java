
public class GarbageTest {

	public int num = 10;
	
	@Override
	public void finalize() // method which runs before garbage collection is executed
	{
		
		System.out.println("Clearing Garbage");
	}
	
	public static void main(String[] args) {
		
		GarbageTest obj1 = new GarbageTest();
		GarbageTest obj2 = new GarbageTest();
		
		obj1.num = 100;
		
		obj1 = null; // Pointed to null now; hence this is eligible for GC
		
		Runtime.getRuntime().gc(); // Will look for null references and perform gc and will call finalize method
	}

}
