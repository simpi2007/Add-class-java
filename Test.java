class Calc{
    public void add(){
    int a = 5,b = 10;
    System.out.println("sum"+(a+b));
}
public void prod(){
    int a = 5,b = 10;
    System.out.println("prod"+(a*b));

}
}

public class Test {
    public static void main(String args[]){
        Calc A = new Calc();
         Calc A1= new Calc();
        A.add();
        A.prod();
        System.out.println("Hello world");
    }
    
}
