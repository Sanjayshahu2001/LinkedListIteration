import java.util.LinkedList;

public class Iterate2 {

	public static void main(String[] args) {
		LinkedList<String> k=new LinkedList<String>();
		k.add("Red");
		k.add("Green");
		k.add("Black");
		k.add("White");
		k.add("Pink");
		k.add("Yellow");
		
		for(int i=0;i<k.size();i++)
		{
			System.out.println(k.get(i));
		}

	}

}
