class Copy{
    String name;
    int age;

    Copy(String name, int age){
        this.name = name;
        this.age = age;
    }

    Copy(Copy c){
        this.name = c.name;
        this.age = c.age;
    }

    void display(){
        System.out.println(name + " " + age);
    }

    public static void main(String[] args){
        String n = "Vaibhav Bajpai";
        int a = 20;
        Copy c = new Copy(n,a);
        Copy me = new Copy(c);

        me.display();

        System.out.println(me.name);
    }
}