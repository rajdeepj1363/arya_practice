public interface Work {
	public void doSomething();
	
	public default void dm()
	{
		System.out.println("hi");
		
	}
	
	public static void dm1()
	{
		System.out.println("hi");
		
	}
}
