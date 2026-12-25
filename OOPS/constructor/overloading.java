class overloading{
    String name;
    int age;

    overloading(){
        name = "Unknown";
        age = 0;
    }

    overloading(String n){
        name = n;
        age = 0;
    }

    overloading(String n, int a){
        name = n;
        age = a;
    }

    void display(){
        System.out.println(name + " " + age);
    }

    public static void main(String[] args){
        overloading o1 = new overloading();
        overloading o2 = new overloading("Vaibhav");
        overloading o3 = new overloading("Manu",19);

        o1.display();
        o2.display();
        o3.display();

    }
}