import java.util.Scanner;

public class Assignment1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Сhoose the method (1-4):");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter n: ");
                int n1=sc.nextInt();
                System.out.println("Result of 1st: "+sumOfSquares(n1));
                break;
            case 2:
                System.out.println("Enter the number of elements: ");
                int n2=sc.nextInt();
                int[] arr=new int[n2];
                System.out.println("Enter "+n2+" numbers: ");
                for(int i=0; i<n2; i++){
                    arr[i]=sc.nextInt();
                }
                System.out.println("Result of 2nd: "+sumArray(arr, n2));
                break;
            case 3:
                System.out.println("Enter n: ");
                int n=sc.nextInt();
                System.out.println("Enter b: ");
                int b=sc.nextInt();
                System.out.println("Result of 3rd: "+sumPow(b, n));
                break;
            case 4:
                System.out.println("Enter N: ");
                int n3=sc.nextInt();
                System.out.println("Enter the sequence: ");
                revSeq(n3, sc);
                break;
        }
    }
    //1
    /**
     * O(n)
     * The function calls itself n times until it reaches the base case (n=1).
     * Each call performs constant time operations (multiplication and addition),
     * so the total time grows linearly with the input n.
     */
    public static int sumOfSquares(int n){
        if(n==1){
            return 1;
        }
        return(n*n)+sumOfSquares(n-1);
    }
    //2
    /**
     * O(n)
     * The algorithm processes each of the n elements exactly once
     * through recursive calls. The number of operations is proportional to
     * the size of the array part being summed.
     */
    public static int sumArray(int[] arr, int n){ //O(n)
        if (n<=0){
            return 0;
        }
        return arr[n-1]+sumArray(arr, n-1);
    }
    //3
    /**
     * O(n)
     * There are n recursive steps. In each step, we calculate b^n
     * and add it to the sum. Since there are n such additions, the complexity is linear.
     */
    public static int sumPow(int b, int n){ //O(n)
        if (n == 0) {
            return 1;
        }
        return (int) Math.pow(b, n) + sumPow(b, n-1);
    }
    //4
    /**
     * O(n)
     * Each of the n numbers is read once.
     * Although no array is used, the recursion creates n stack frames
     * to store the 'current' variable for each number before printing.
     */
    public static void revSeq(int n, Scanner sc){ //O(n)
        if(n==0) return;
        int current=sc.nextInt();
        revSeq(n-1, sc);
        System.out.print(current+" ");
    }
}