@FunctionalInterface
interface ProgramInterface{
    void disp();
}

public class Main1{
    public static void main(String[] args){
        ProgramInterface p = (a,b) ->{
            {
            System.out.println("Inside disp1");
        }
    };
    p.disp1(12,20);
  }
}

public class Main2{
    public static void main(String[] args) {
       ProgramInterface p = (a,b) -> System.out.println("Inside disp");
       p.disp1(10, 20);  
    }
}
