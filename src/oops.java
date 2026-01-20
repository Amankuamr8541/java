class Student{
    String name;
    int age;

    void getInfo()
    {
        System.out.println("the name of student :" + this.name);
        System.out.println("the name of age     :" + this.age);
    }
}

public class oops {
    static void main(String[] args){
        Student s1=new Student();
        s1.name="Aman";
        s1.age=21;
        s1.getInfo();


       Student s2 =new Student();
       s2.name="yug";
       s2.age=20;
       s2.getInfo();
    }
}