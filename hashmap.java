package yaswanthh;

import java.util.*;
public class hashmap{
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"chitra");
		s.put(102,"yash");
		s.put(103,"kiran");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("kiran"));
		System.out.println(s.size());
		s.remove(101,"chitra");
		System.out.println(s);
	}
}