package basicmedium;

public class factorsofnum {
    public static void main(String[] args){
        int countOfFactors = factors(5);
        System.out.println("facors count "+countOfFactors );
    }
    public static int factors(int A){
        int count =0;
        for(int i=1; i*i<=A;i++){
            if(A%i==0){
                if(i*i==A){
                    count += 1;
                }
                else{
                    count += 2;
                }
            }
        }
        return count;
    }
    
}
