// java does'nt support multiple inheritance through classes but java support multiple inheritance of type through interface

interface A{
    void showA();
}

interface B{
    void showB();
}

class C implements A,B{
    public void showA(){
        System.out.println("A");
    }
    public void showB(){
        System.out.println("B");
    }
}

class Demo{
    public static void main(String[] args){
        C c = new C();
        c.showA();
        c.showB();
    }
}