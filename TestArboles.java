package tests;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import exercise2.Exercise2Binary;
import exercise2.Exercise2BinarySolved;
import exercise2.Exercise2Nary;
import exercise2.Exercise2NarySolved;
import us.lsi.common.String2;
import us.lsi.streams.Stream2;
import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.Tree;

public class TestArboles {
	public static void main(String[] args) {
		testEjercicio2Binary();
		testEjercicio2BinarySolved();
		testEjercicio2Nary();
		testEjercicio2NarySolved();
	}



	private static void testEjercicio2BinarySolved() {
		cabecera(2, "BinarySolved");
		Stream2.file("resources/Exercise2Binary.txt")
		.forEach(linea -> {
			String[] partes = linea.split(";");
			BinaryTree<String> bt = BinaryTree.parse(partes[0]);
			Integer k = Integer.parseInt(partes[1]);
			List<Integer> r = Exercise2BinarySolved.cadenasPorNivel(bt, k);
			String2.toConsole("Arbol de entrada %s, k = %s \nResultado = %s", bt, k, r);
		});
	}	
	
	private static void testEjercicio2Binary() {
		cabecera(2, "Binary");
		Stream2.file("resources/Exercise2Binary.txt")
		.forEach(linea -> {
			String[] partes = linea.split(";");
			BinaryTree<String> bt = BinaryTree.parse(partes[0]);
			Integer k = Integer.parseInt(partes[1]);
			List<Integer> r = Exercise2Binary.cadenasPorNivel(bt, k);
			String2.toConsole("Arbol de entrada %s, k = %s \nResultado = %s", bt, k, r);
		});
	}
	
	private static void testEjercicio2NarySolved() {
		cabecera(2, "NarySolved");
		Stream2.file("resources/Exercise2Nary.txt")
		.forEach(linea -> {
			String[] partes = linea.split(";");
			Tree<String> bt = Tree.parse(partes[0]);
			Integer k = Integer.parseInt(partes[1]);
			List<Integer> r = Exercise2NarySolved.cadenasPorNivel(bt, k);
			String2.toConsole("Arbol de entrada %s, k = %s \nResultado = %s", bt, k, r);
		});
	}	
	
	private static void testEjercicio2Nary() {
		cabecera(2, "Nary");
		Stream2.file("resources/Exercise2Nary.txt")
		.forEach(linea -> {
			String[] partes = linea.split(";");
			Tree<String> bt = Tree.parse(partes[0]);
			Integer k = Integer.parseInt(partes[1]);
			List<Integer> r = Exercise2Nary.cadenasPorNivel(bt, k);
			String2.toConsole("Arbol de entrada %s, k = %s \nResultado = %s", bt, k, r);
		});
	}	



	private static void cabecera(Integer ne, String msg) {
		String2.toConsole("\n%s\nEJERCICIO %d - %s\n%s\n", linea("."), ne, msg, linea("."));
	}
	
	private static String linea(String s) {
		return IntStream.range(0, 75).mapToObj(i->s).collect(Collectors.joining());
	}
	
}
