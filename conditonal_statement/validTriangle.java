class validTriangle{
    public static void main(String[] args){
        int H = 5;
        int P = 4;
        int B = 3;

        if(P+B > H){
            System.out.println("Yes, It's a valid triangle");
        }
        else{
            System.out.println("No, it's not a valid triangle");
        }
    }
}