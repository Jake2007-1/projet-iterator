import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> base = new ArrayList<>(Arrays.asList(
                "X","A","X","B","X","X","C","X","D"
        ));

        System.out.println(base);

        //1 for-each + remove = erreur
//        ArrayList<String> l1 = new ArrayList<>(base);
//
//        for (String s: l1){
//            if (s.equals("X")) {
//                l1.remove(s);
//            }
//        }

        //2a for index (i++)  + remove[i] = élements sautées

        ArrayList<String> l2a = new ArrayList<>(base);
        for (int i = 0; i < l2a.size(); i++){
            if (l2a.get(i).equals("X")) {
                l2a.remove(i);
            }

        }
        System.out.println(l2a);

        ArrayList<String> l2b = new ArrayList<>(base);
        for (int i = 0; i < l2b.size(); i++){
            if (l2b.get(i).equals("X")) {
                l2b.remove(i);
                i--;
            }

        }
        System.out.println(l2b);
        //utilisation d'un itérateur
        ArrayList<String> l3 = new ArrayList<>(base);
        Iterator<String> it = l3.iterator();

        while (it.hasNext()){
            String s = it.next();
            if (s.equals("X"))
                it.remove();
        }

        System.out.println(l3);

    }

}
