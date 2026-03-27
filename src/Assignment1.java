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
    public static int sumOfSquares(int n){ //O(n)
        if(n==1){
            return 1;
        }
        return(n*n)+sumOfSquares(n-1);
    }
    //2
    public static int sumArray(int[] arr, int n){ //O(n)
        if (n<=0){
            return 0;
        }
        return arr[n-1]+sumArray(arr, n-1);
    }
    //3
    public static int sumPow(int b, int n){ //O(n)
        if (n == 0) {
            return 1;
        }
        return (int) Math.pow(b, n) + sumPow(b, n-1);
    }
    //4
    public static void revSeq(int n, Scanner sc){ //O(n)
        if(n==0) return;
        int current=sc.nextInt();
        revSeq(n-1, sc);
        System.out.print(current+" ");
    }
}