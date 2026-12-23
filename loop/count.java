class Count{
    public static void main(String[] args){
        int num = 5674;

        int b = (int)Math.log10(num)+1;
        System.out.println(b);


        //another way
        int sum = 0;
        boolean a = true;
        while(a){
            sum++;
            num/=10;
            if(num==0){
                a = false;
            }
        }
        System.out.println(sum);
    }
}