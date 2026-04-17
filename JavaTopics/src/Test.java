import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
//		
		List<Integer> list = Arrays.asList(1,2,3,4,1,2);
		
		HashSet<Integer> st = new HashSet<Integer>();
		System.out.println(list.stream().filter((num)->st.add(num)).collect(Collectors.toList()));
//		
		
		String a = "abcabcdeghb";
		String maxSub = "";
		String temp = "";
		int startIndex = 0;
		int count = 0;
		for(int i=0;i<a.length();i++)
		{
			if(temp.equals("")){
				temp += a.charAt(i);
				startIndex = i;
			}
			else if(temp.contains(Character.toString(a.charAt(i)))) //abc
			{
//				System.out.println("1--> "+temp);
				if(maxSub.length()<temp.length())
				{
					maxSub = temp;					
				}
//				System.out.println("2--> "+maxSub);
				temp = "";
				i = startIndex;
			}
			else
				temp += a.charAt(i);
			count++;
		}
		System.out.println(maxSub);
		System.out.println(count);

	}

}
