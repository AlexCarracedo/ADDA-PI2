package exercise2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.BEmpty;
import us.lsi.tiposrecursivos.BLeaf;
import us.lsi.tiposrecursivos.BTree;

import us.lsi.tiposrecursivos.BinaryTree;

public class Exercise2Binary {
	////////////////////////////////////////////////////////////////////////////
	// 2. Dado un árbol binario de cadena de caracteres y un entero k,        //
	// diseñe un algoritmo que devuelva una lista de enteros de forma que     //
	// el elemento i-ésimo de la lista sea el número de cadenas del nivel i   //
	// con longitud mayor que k.                                              //
	////////////////////////////////////////////////////////////////////////////
		
	public static List<Integer> cadenasPorNivel(BinaryTree<String> tree, int k){
		return cadenasPorNivel(tree, k, 0, new HashMap<>());
	}
	
	private static List<Integer> cadenasPorNivel(BinaryTree<String> tree, int k, Integer ac, Map<Integer, Integer> mapa) {
		switch (tree) {
		case BEmpty() -> {;}
		case BLeaf(var lb) -> {
			if(!mapa.containsKey(ac)) {
				mapa.put(ac, 0);
			}
			if(lb.length() > k) {
				Integer ac1 = Integer.valueOf((int) ac);
				Integer numCad = mapa.get(ac1) + 1;
				mapa.put(ac1, numCad);
			}
		}
		case BTree(var lb, var lt, var rt) -> {
			if (!mapa.containsKey(ac)) {
				mapa.put(ac, 0);
			}
			if(lb.length() > k) {
				Integer ac1 = Integer.valueOf((int) ac);
				Integer numCad = mapa.get(ac1) + 1;
				mapa.put(ac1, numCad);
			}
			cadenasPorNivel(lt, k, ac+1, mapa);
			cadenasPorNivel(rt, k, ac+1, mapa);
		}
		}
		return mapa.entrySet().stream().sorted(Map.Entry.comparingByKey())
				.map(Map.Entry::getValue).collect(Collectors.toList());
	}
}
