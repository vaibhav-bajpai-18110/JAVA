class Student{
    String name;
    int age;

    void display(){
        System.out.println(name + " is studing");
    }

    public static void main(String[] args){

        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Vaibhav";
        s1.age = 20;

        s2.name = "Manya";
        s2.age = 19;

        System.out.println(s1.name);
        System.out.println(s1.age);
        s1.display();
        System.out.println(" ");
        System.out.println(s2.name);
        System.out.println(s2.age);
        s2.display();

    }
}