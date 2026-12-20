class Bitwise{
    public static void main(String[] args){
        int a = 5;   //0101
        int b = 4;   //0100

        System.out.println(a & b);     //0101  &   0100 {0 & 0 == 0;    1 & 1 == 1;     0 & 0 == 0;     1 & 0 ==0}
        System.out.println(a | b);     //0101  |   0100 {0 | 0 == 0;    1 | 1 == 1;     0 | 0 == 0;     1 | 0 ==1}
        System.out.println(a ^ b);     //0101  ^   0100 {0 ^ 0 == 0;    1 ^ 1 == 0;     0 ^ 0 == 0;     1 ^ 0 ==1}
        System.out.println(~a);        //  ~a  == -(a+1);
    }
}