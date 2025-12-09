package exercise2;

import java.util.ArrayList;
import java.util.List;

import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.BEmpty;
import us.lsi.tiposrecursivos.BLeaf;
import us.lsi.tiposrecursivos.BTree;

public class Exercise2BinarySolved {
	
	public static List<Integer> cadenasPorNivel(BinaryTree<String> Tree, int k){
		List<Integer> res = new ArrayList<>();
		contarCadenas(Tree,k, 0, res);
		return res;
	}
	
	private static void contarCadenas(BinaryTree<String> tree, int k, int nivel, List<Integer> res) {
		if (res.size() <= nivel) {
			res.add(0);
		}
		switch (tree) {
			case BEmpty() -> {}
			case BLeaf(var label) -> {
				if (label.length() > k)
					res.set(nivel, res.get(nivel) + 1);
			}
			case BTree<String> t -> {
				if (t.label().length() > k) 
					res.set(nivel, res.get(nivel) + 1);
				contarCadenas(t.left(), k, nivel + 1, res);
				contarCadenas(t.right(), k, nivel + 1, res);
			}
		}
	}
}
