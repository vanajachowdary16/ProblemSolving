package basicmedium;

public class primenumber {
    public static void main(String[] args){

        System.out.println(isPrime(5));
    }
    public static int isPrime(int A){
        if(A==1) return 0;
        for(int i=2; i*i<=A; i++){
            if(A%i==0) return 0;
        }
        return 1;
    }
}
