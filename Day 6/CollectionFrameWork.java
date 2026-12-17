//The Java Collections Framework provides a set of interfaces (like List, Set, and Map) and a set of classes (ArrayList, HashSet, HashMap, etc.) that implement those interfaces.
/*   
Interface	  Common Classes	             Description 
List	   ArrayList, LinkedList	            Ordered collection that allows duplicates

Set	    HashSet, TreeSet, LinkedHashSet	  Collection of unique elements

Map   	HashMap, TreeMap, LinkedHashMap  	Stores key-value pairs with unique keys
*/
import java.util.ArrayList;
import java.util.List;
public class CollectionFrameWork {
    public static void main(String[] args) {
    List<String> names = new ArrayList<>();
    names.add("Asha");
    names.add("Rahul");
    names.add("Meera");
    names.add("Asha"); // duplicate is allowed

    System.out.println(names);
    System.out.println("First: " + names.get(0));
    System.out.println("Size: " + names.size());

    names.set(1, "Rohan");
    names.remove("Meera");
        System.out.println(names);
    }
}