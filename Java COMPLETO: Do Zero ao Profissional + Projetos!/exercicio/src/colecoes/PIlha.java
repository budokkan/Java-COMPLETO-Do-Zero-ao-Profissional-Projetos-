package colecoes;

import java.util.Deque;
import java.util.ArrayDeque;

public class PIlha {

	public static void main(String[] args) {
		
		Deque<String> livros = new ArrayDeque<String>();
		
		livros.add("o pequeno principe");
		livros.push("don queixote");
		livros.push("o hobbit");
		
		System.out.println(livros.peek());
		System.out.println(livros.element());
		
		System.out.println(livros.pop());
		System.out.println(livros.poll());
		System.out.println(livros.poll());
		System.out.println(livros.poll());
		System.out.println(livros.poll());
		System.out.println(livros.pop());
	//  system.out,println(livros.remove());
		
	    //livros.size();
		//livros.clear();
		//livros.contains();
		//livros.isEmpty();
		
	
	}
}
