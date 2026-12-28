public class Recursion_Basics {
    static void print(int n){
        if(n==0) return;//base case

        print(n-1);//recursive call
        System.out.println(n);
    }
    public static void main(String[] args) {
        // print(10);
        System.out.println(fibo(5));
    }

    static int fibo(int n){
        if(n<=1){
            return 0;
        }
        else if(n==2){
            return 1;
        }
        else{
            return fibo(n-1)+fibo(n-2);
        }
    }
}
