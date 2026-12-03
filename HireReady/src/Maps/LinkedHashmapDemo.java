
public class LinkedHashmapDemo {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String> lhm = new LinkedHashMap();
        lhm.put(1, "Anu");
        lhm.put(2, "Kiran");
        lhm.put(2, "Ravi");

        System.out.println(lhm);
        System.out.println("Adv_for loop");
        for (Map > Entry < Integer, String > entry:lhm.entrySet()){
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
