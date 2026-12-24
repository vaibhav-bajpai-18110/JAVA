class calculator{
    int add(int a, int b){
        return a+b;
    }

    int multiply(int a,int b){
        return a*b;
    }

    public static void main(){
        calculator c = new calculator();
        int a = 9,b = 10;

        int resultAdd = c.add(a,b);
        System.out.println(resultAdd);

        int resultMulti = c.multiply(a,b);
        System.out.println(resultMulti);
    }
}
