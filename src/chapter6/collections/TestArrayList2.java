package chapter6.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestArrayList2 {

	public static void main(String[] args) {
		// 제네릭을 쓰지 않았을 때의 문제점. 
		// 다양한 타입의 값을 넣고 값을 꺼낼 때 에러 발생하는 것을 런타임에야 알 수 있음. 
		//		ArrayList oldList = new ArrayList();
		//		oldList.add("Hello");
		//		oldList.add(10); // autoboxing : int => Integer
		//		
		//		for(int i=0;i<oldList.size();i++) {
		//			String value = (String)oldList.get(i);
		//			System.out.println(value);
		//		}
		
		// 아래처럼 제네릭 사용하면 컴파일 시점에 오류 감지 가능
		ArrayList<String> newList = new ArrayList<>();
		newList.add("hello");
		
		// Set
		Set<String> mySet = new HashSet<>();
		mySet.add("Java");
		mySet.add("Spring");
		mySet.add("Java");
		mySet.add("Boot");
		
		for (String value : mySet) {
			System.out.println(value);
		}
		
		// <> 제네릭
		List<String> list = new ArrayList<>();
		addValues(list);
		printValues(list);
	}
	
	public static void  addValues(List<String> values) {
		values.add("고길동");
		values.add("둘리");
		values.add("희동이");
	}
	
	public static void printValues(List<String> values) {
		for(String value : values ) {
			System.out.println(value);
		}//for
	}
	
}
