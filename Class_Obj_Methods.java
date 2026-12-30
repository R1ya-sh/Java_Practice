class trial{
String t1;
int t2;
String st;
void verdict(){
    System.out.println("Simple trial class verdict object call!\nThe Verdict is -> Guilty!!");
}
trial(String status){
    st=status;
}
}
public class Class_Obj_Methods {
    public static void main(String[] args){
        trial t=new trial("Final/Done");
        t.t1="Crime - Robbery";
        t.t2=101;
        System.out.println("Details known: "+t.t1+" and "+t.t2);
        t.verdict();

    }
}

