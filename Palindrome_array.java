import java.util.Scanner;

class Palindrome_Array{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size: ");
        int size=sc.nextInt();
        int a[] = new int[size];

        for(int i=0; i<size; i++){
            System.out.println("Enter the Array Value: ");
            a[i]=sc.nextInt();
        }

        for(int i=0; i<size; i++){
            int rev=0;
            int n=a[i];

            while(n>0){
                int rem=n%10;
                rev=rev*10+rem;
                n=n/10;
            }

            if(rev==a[i]){
                System.out.println(a[i] + " is a Palindrome Number");
            }
            else{
                System.out.println(a[i] + " is not a Palindrome Number");
            }
        }        
    }
}