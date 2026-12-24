class Demo{
    
    //Instance method ==> Belong to an object and normally requires an object reference to be called.
    void show(){
        System.out.println("Instance Method");
    }

    //Static method ==> Belong to the class and can be called using the class name.
    static void display(){
        System.out.println("Static Method");
    }

    public static void main(String[] args){
        Demo d = new Demo;
        d.show(); 
        Demo.display();     //can't not be called using object ONLY be called by class name 
    }
}