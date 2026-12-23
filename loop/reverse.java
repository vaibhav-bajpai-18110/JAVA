class reverseDigit{
    public static void main(String[] args){
        int rev = 0;
        int num = 9876;
        boolean a = true;
        while(a){
            int b = num%10;
            rev = rev*10+b;
            num/=10;
            if(num == 0){
                a = false;
            }
        }
        System.out.println(rev);
    }
}