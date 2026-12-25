class parameterized{
    String name;
    int age;

    parameterized(String n,int a){
        name = n;
        age = a;
    }

    void display(){
        System.out.println(name+" "+age);
    }

    public static void main(String[] args){
        parameterized p = new parameterized("vaibhav",20);
        parameterized q = new parameterized("Manya",19);

        p.display();
        q.display();
    }
}