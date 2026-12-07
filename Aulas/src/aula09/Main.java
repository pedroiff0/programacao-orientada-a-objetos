package aula09;

public class Main {

	public static void main(String[] args) {
		
		Pessoa p1 = new Pessoa("Anderson", "123.456.789-10");
		Pessoa p2 = p1; 
		
		System.out.println(p1==p2);
		System.out.println(p1.equals(p2));
		
		Pessoa p3 = new Pessoa("Anderson", "123.456.789-10");
		Pessoa p4 = new Pessoa("Pedro", "123.456.789-10"); 
		
		System.out.println(p3==p4);
		System.out.println(p3.equals(p4));
		
		
		Object obj2 = new Object();
		Object obj1 = new Object();
		
		Pessoa p5 = new Pessoa("Anderson", "123.456.789-10");
		Pessoa p6 = new Pessoa("Pedro", "123.456.789-10");
		
		System.out.println(obj1.hashCode());
		System.out.println(obj2.hashCode());
		
		
		System.out.println(p5.hashCode());
		System.out.println(p6.hashCode());
		
	}
	
}
