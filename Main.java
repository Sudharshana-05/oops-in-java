import java.util.Arrays;

class Students {
    String name;
    int rollno;
    int marks;

   Students(){

        //calling a constructor from another constructor
       this("xyz",1010,76);// new Students()

    }
    Students(String name,int rollno,int marks){
        this.name=name;
        this.rollno=rollno;
        this.marks=marks;
    }
    void goodMorning(){
        System.out.println("Hello good morning "+name);
    }

    void change(String newName){
        name=newName;
        System.out.println("Name gets changed "+newName);
    }
}
class C{
    final int n=90;
    String name;
    public C(String name){

        this.name=name;
    }
    protected void finalize() throws Throwable{
        System.out.println("destroyed");

    }

}
public class Main {
    public static void main(String[] args) {
        String[] name = new String[10];
        int[] rollno = new int[10];
        int[] marks = new int[10];
        Students[] student = new Students[10];

        Students s1 = new Students();
        s1.name = "Sudharshana";
        s1.rollno = 100;
        s1.marks = 25;
        System.out.println(s1.name);
        System.out.println(s1.rollno);
        System.out.println(s1.marks);
        s1.goodMorning();
        s1.change("Abc");
        s1.goodMorning();
        Students s2 = new Students();
        System.out.println(s2.name);
        System.out.println(s2.rollno);
        System.out.println(s2.marks);
        Students s3 = new Students();
        Students s4 = s3;//s3,s4 will be created in the stack memory . both are pointing
        //to the same object
        s3.name = "hello me ";
        s3.rollno = 1009;
        s3.marks = 90;
        System.out.println(s4.name);//hello me
        System.out.println(s4.rollno);//1009
        System.out.println(s4.marks);//90
//WRAPPER CLASS
        Integer num = 40;// num is an abject of type integer. so now num has many properties and functions


        int a = 10;
        int b = 30;
        swap1(a, b);
        System.out.println("a= " + a + "b= " + b);// a=10 b=30 (it won't change)
        // using wrapper class
        Integer c = 40;
        Integer d = 90;
        swap2(c, d);
        System.out.println("a= " + a + "b= " + b);// a=10 b=30 (it won't change)


        final C student1=new C("xyz");// this is allowed
      // student1=new C("adsf");//<- this is not allowed
   // when a non primitive is final, we cannot reassign it

        C obj;
        for(int i=0;i<100000000;i++){
            obj=new C("alice");
        }


    }


    static void swap1(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
    }

    // this is because of final class . final class restricts the content to be modified
    static void swap2(Integer c, Integer d) {
        Integer t = c;
        c = d;
        d = t;
    }

}
