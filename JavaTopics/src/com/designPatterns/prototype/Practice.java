package com.designPatterns.prototype;

//We create objects with the existing object itself to by copying the existing ones.


public class Practice implements Prototype {
	
	private String name;
	private String mob;
	
	
	public Practice() {}
	public Practice(String name, String mob)
	{
		this.name = name;
		this.mob = mob;
	}
	
	public Prototype getClone()
	{
		return new Practice(this.name, this.mob);
	}
	
	
	
	@Override
	public String toString() {
		return "Practice [name=" + name + ", mob=" + mob + "]";
	}
	public static void main(String[] args)
	{
		Practice p1 = new Practice("Rajdeep", "7003");
		Practice p2 = (Practice) p1.getClone();
		
		System.out.println(p1.toString());
		System.out.println(p2.toString());
	}
}
