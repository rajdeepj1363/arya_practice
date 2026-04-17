package com.designPatterns.builderDesignPatter;

public class Practice {

	private String name;
	private String mob;
	
	public Practice()
	{
		
	}
	public Practice(PracticeBuilder obj)
	{
		this.name = obj.name;
		this.mob = obj.mob;
	}
	
	static class PracticeBuilder
	{
		private String name;
		private String mob;
		
		public PracticeBuilder setName(String name)
		{
			this.name = name;
			return this;
		}
		
		public PracticeBuilder setMob(String mob)
		{
			this.mob = mob;
			return this;
		}
		
		public Practice build()
		{
			return new Practice(this);
		}
	}
	public static void main(String[] args) {
		
		Practice obj = new PracticeBuilder().setName("Rajdeep").setMob("7030499720").build();
		
		System.out.println(obj.name);
		System.out.println(obj.mob);

	}

}
