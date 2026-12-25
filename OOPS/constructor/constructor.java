class constructor{
    String name;
    int age;

    constructor(){
        name = "Ramu";
        age = 25;
    }

    void display(){
        System.out.println(name+" "+age);
    }

    public static void main(String[] args){
        constructor c = new constructor();
        c.display();
    }
}