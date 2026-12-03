
public class TreeMapDemo {

    public static void main(String[] args) {
        TreeMap<Integer, String> lhm = TreeMap();
        tm.put(1, "Anu");
        tm.put(2, "Kiran");
        tm.put(2, "Ravi");

        System.out.println(tm);
        System.out.println("Adv_for loop");
        for (Map > Entry < Integer, String > entry:tm.entrySet()
            
        ){
        System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
