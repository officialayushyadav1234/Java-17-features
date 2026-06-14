package Java_17_Features.Pattern_Matching_for_Switch;

public class PatternMatchingDemo {

	public static void main(String[] args) {

		Object obj = "Hello Java 17";

		switch (obj) {
		case String s -> System.out.println("String Value: " + s);

		case Integer i -> System.out.println("Integer Value: " + i);

		case Double d -> System.out.println("Double Value: " + d);

		default -> System.out.println("Unknown Type");
		}
	}
}
