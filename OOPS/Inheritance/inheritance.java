class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}

// derived class or child class;
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}

class Main{
    public static void main(String[] args){
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}