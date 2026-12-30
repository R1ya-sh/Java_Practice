class tomato{
    void type(String fruit){
        System.out.println(fruit);
    }
    void type(String fruit, String vegi){
        System.out.println(fruit+" "+vegi);
    }
}
public class Overloading {
    public static void main(String[] args){
        tomato t=new tomato();
        t.type("Tomato is a fruit!");
        t.type("Tomato is a fruit!"+" "+"Tomato is also a vegetable!");

    }
}
