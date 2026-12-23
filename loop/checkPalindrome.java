class checkPalindrome{
    public static void main(String[] args){
        int original = 1331;
        int a = original;
        int rev = 0;
        boolean x = true;
        while(x){
            int b = a%10;
            rev=rev*10+b;
            a/=10;
            if(a==0){
                x = false;
            }
        }
        if(rev == original){
            System.out.println("yes, It's a palindrome");
        }
    }
}