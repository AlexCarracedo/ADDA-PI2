package exercise2;
import java.util.ArrayList;
import java.util.List;
import us.lsi.tiposrecursivos.Tree;
import us.lsi.tiposrecursivos.TEmpty;
import us.lsi.tiposrecursivos.TLeaf;
import us.lsi.tiposrecursivos.TNary;


public class Exercise2NarySolved {

    public static List<Integer> cadenasPorNivel(Tree<String> tree, int k) {
        List<Integer> res = new ArrayList<>();
        contarCadenas(tree, k, 0, res); 
        return res;
    }

    private static void contarCadenas(Tree<String> tree, int k, int nivel, List<Integer> res) {
        if (res.size() <= nivel) {
            res.add(0);
        }
        switch (tree) {
            case TEmpty() -> {}
            case TLeaf(var label) -> {
                if (label.length() > k)
                    res.set(nivel, res.get(nivel) + 1); //
            }
            case TNary(var label, var children) -> {
                if (label.length() > k) 
                    res.set(nivel, res.get(nivel) + 1); 
                for (Tree<String> child : children) {
                    contarCadenas(child, k, nivel + 1, res);
                }
            }
        }
    }
}

