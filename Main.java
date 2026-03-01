import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of the array: ");
        int size = sc.nextInt();
        int [] a = new int[size];

        System.out.println("Enter elements of the array: ");
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
        }

        System.out.println("maximum contigous sum: "+ maxArraySum(a));

    }

    static int maxArraySum(int[] a){
        int size=a.length;
        int max_so_far=Integer.MIN_VALUE,max_ending_here=0;

        for (int i=0;i<size;i++){
            max_ending_here=max_ending_here+a[i];

        if(max_so_far<max_ending_here)
            max_so_far=max_ending_here;
        if(max_ending_here<0)
            max_ending_here=0;
    }
    return max_so_far;
    }
}
