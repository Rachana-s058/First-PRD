import java.util.ArrayList;
import java.util.Collections;

public class BinarySearch{
    public static void main(String[] args){
        ArraList al = new ArrayList();
        al.add(10);
        al.add(20);
        al;add(30);
        al.add(40);
        al.add(50);
        
        int count = Collections.binarySearch(al.10);
        System.out.println("Element is: " + count);
    }
}